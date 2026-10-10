package com.autostock.autostock.service;

import com.autostock.autostock.entity.*;
import com.autostock.autostock.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class CompraService {

    private final CompraRepository compraRepository;
    private final InventarioRepository inventarioRepository;
    private final MovimientoInventarioRepository movimientoRepository;

    public CompraService(
            CompraRepository compraRepository,
            InventarioRepository inventarioRepository,
            MovimientoInventarioRepository movimientoRepository) {

        this.compraRepository = compraRepository;
        this.inventarioRepository = inventarioRepository;
        this.movimientoRepository = movimientoRepository;
    }

    public List<Compra> listarTodos() {
        return compraRepository.findAll();
    }

    public Compra buscarPorId(Long id) {
        return compraRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Compra no encontrada"));
    }

    @Transactional
    public Compra guardar(Compra compra) {

        if (compra.getFechaCompra() == null) {
            compra.setFechaCompra(LocalDateTime.now());
        }

        if (compra.getEstado() == null) {
            compra.setEstado("REGISTRADA");
        }

        BigDecimal subtotal = BigDecimal.ZERO;

        if (compra.getDetalles() != null) {

            for (DetalleCompra detalle : compra.getDetalles()) {

                if (detalle.getProducto() == null) {
                    throw new RuntimeException("Cada detalle debe tener un producto");
                }

                if (detalle.getCantidad() == null || detalle.getCantidad() <= 0) {
                    throw new RuntimeException("La cantidad debe ser mayor que cero");
                }

                if (detalle.getPrecioUnitario() == null) {
                    throw new RuntimeException("El precio unitario es obligatorio");
                }

                BigDecimal descuento = detalle.getDescuento() != null
                        ? detalle.getDescuento()
                        : BigDecimal.ZERO;

                BigDecimal valor = detalle.getPrecioUnitario()
                        .multiply(BigDecimal.valueOf(detalle.getCantidad()))
                        .subtract(descuento);

                detalle.setSubtotal(valor);
                detalle.setCompra(compra);

                subtotal = subtotal.add(valor);
            }
        }

        BigDecimal impuesto = compra.getImpuesto() != null
                ? compra.getImpuesto()
                : BigDecimal.ZERO;

        compra.setSubtotal(subtotal);
        compra.setTotal(subtotal.add(impuesto));

        Compra compraGuardada = compraRepository.save(compra);

        // Actualizar inventario
        if (compraGuardada.getDetalles() != null) {

            for (DetalleCompra detalle : compraGuardada.getDetalles()) {

                Long productoId = detalle.getProducto().getId();

                Inventario inventario = inventarioRepository
                        .findByProductoId(productoId)
                        .orElse(null);

                if (inventario == null) {

                    inventario = new Inventario();
                    inventario.setProducto(detalle.getProducto());
                    inventario.setCantidad(0);
                    inventario.setUbicacion("BODEGA");
                    inventario.setFechaCreacion(LocalDateTime.now());
                }

                int existenciaAnterior = inventario.getCantidad() != null
                        ? inventario.getCantidad()
                        : 0;

                int existenciaNueva = existenciaAnterior + detalle.getCantidad();

                inventario.setCantidad(existenciaNueva);
                inventario.setFechaActualizacion(LocalDateTime.now());

                inventarioRepository.save(inventario);

                MovimientoInventario movimiento = new MovimientoInventario();

                movimiento.setProducto(detalle.getProducto());
                movimiento.setUsuario(compraGuardada.getUsuario());
                movimiento.setTipoMovimiento("ENTRADA");
                movimiento.setCantidad(detalle.getCantidad());
                movimiento.setExistenciaAnterior(existenciaAnterior);
                movimiento.setExistenciaNueva(existenciaNueva);
                movimiento.setReferenciaTipo("COMPRA");
                movimiento.setReferenciaId(compraGuardada.getId());
                movimiento.setMotivo("Entrada por compra");
                movimiento.setFechaMovimiento(LocalDateTime.now());

                movimientoRepository.save(movimiento);
            }
        }

        return compraGuardada;
    }

    public void eliminar(Long id) {
        compraRepository.deleteById(id);
    }
}