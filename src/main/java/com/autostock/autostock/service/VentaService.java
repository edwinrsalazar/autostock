package com.autostock.autostock.service;

import com.autostock.autostock.entity.*;
import com.autostock.autostock.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class VentaService {

    private final VentaRepository ventaRepository;
    private final InventarioRepository inventarioRepository;
    private final MovimientoInventarioRepository movimientoRepository;

    public VentaService(
            VentaRepository ventaRepository,
            InventarioRepository inventarioRepository,
            MovimientoInventarioRepository movimientoRepository) {

        this.ventaRepository = ventaRepository;
        this.inventarioRepository = inventarioRepository;
        this.movimientoRepository = movimientoRepository;
    }

    public List<Venta> listarTodos() {
        return ventaRepository.findAll();
    }

    public Venta buscarPorId(Long id) {
        return ventaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Venta no encontrada"));
    }

    @Transactional
    public Venta guardar(Venta venta) {

        if (venta.getFechaVenta() == null) {
            venta.setFechaVenta(LocalDateTime.now());
        }

        if (venta.getEstado() == null) {
            venta.setEstado("REGISTRADA");
        }

        BigDecimal subtotal = BigDecimal.ZERO;

        if (venta.getDetalles() != null) {

            for (DetalleVenta detalle : venta.getDetalles()) {

                if (detalle.getProducto() == null) {
                    throw new RuntimeException(
                            "Cada detalle debe tener un producto");
                }

                if (detalle.getCantidad() == null || detalle.getCantidad() <= 0) {
                    throw new RuntimeException(
                            "La cantidad debe ser mayor que cero");
                }

                if (detalle.getPrecioUnitario() == null) {
                    throw new RuntimeException(
                            "El precio unitario es obligatorio");
                }

                Long productoId = detalle.getProducto().getId();

                Inventario inventario = inventarioRepository
                        .findByProductoId(productoId)
                        .orElseThrow(() -> new RuntimeException(
                                "El producto no tiene inventario"));

                int existencia = inventario.getCantidad() != null
                        ? inventario.getCantidad()
                        : 0;

                if (detalle.getCantidad() > existencia) {
                    throw new RuntimeException(
                            "Stock insuficiente para el producto ID "
                                    + productoId
                                    + ". Disponible: "
                                    + existencia
                                    + ", solicitado: "
                                    + detalle.getCantidad());
                }

                BigDecimal descuento = detalle.getDescuento() != null
                        ? detalle.getDescuento()
                        : BigDecimal.ZERO;

                BigDecimal valor = detalle.getPrecioUnitario()
                        .multiply(BigDecimal.valueOf(detalle.getCantidad()))
                        .subtract(descuento);

                detalle.setSubtotal(valor);
                detalle.setVenta(venta);

                subtotal = subtotal.add(valor);
            }
        }

        BigDecimal impuesto = venta.getImpuesto() != null
                ? venta.getImpuesto()
                : BigDecimal.ZERO;

        BigDecimal descuentoVenta = venta.getDescuento() != null
                ? venta.getDescuento()
                : BigDecimal.ZERO;

        venta.setSubtotal(subtotal);

        venta.setTotal(
                subtotal
                        .add(impuesto)
                        .subtract(descuentoVenta)
        );

        Venta ventaGuardada = ventaRepository.save(venta);

        // Descontar inventario
        if (ventaGuardada.getDetalles() != null) {

            for (DetalleVenta detalle : ventaGuardada.getDetalles()) {

                Long productoId = detalle.getProducto().getId();

                Inventario inventario = inventarioRepository
                        .findByProductoId(productoId)
                        .orElseThrow(() -> new RuntimeException(
                                "Inventario no encontrado"));

                int existenciaAnterior = inventario.getCantidad();

                int existenciaNueva =
                        existenciaAnterior - detalle.getCantidad();

                inventario.setCantidad(existenciaNueva);
                inventario.setFechaActualizacion(LocalDateTime.now());

                inventarioRepository.save(inventario);

                MovimientoInventario movimiento =
                        new MovimientoInventario();

                movimiento.setProducto(detalle.getProducto());
                movimiento.setUsuario(ventaGuardada.getUsuario());
                movimiento.setTipoMovimiento("SALIDA");
                movimiento.setCantidad(detalle.getCantidad());
                movimiento.setExistenciaAnterior(existenciaAnterior);
                movimiento.setExistenciaNueva(existenciaNueva);
                movimiento.setReferenciaTipo("VENTA");
                movimiento.setReferenciaId(ventaGuardada.getId());
                movimiento.setMotivo("Salida por venta");
                movimiento.setFechaMovimiento(LocalDateTime.now());

                movimientoRepository.save(movimiento);
            }
        }

        return ventaGuardada;
    }

    public void eliminar(Long id) {
        ventaRepository.deleteById(id);
    }
}