package com.tienda.ventas.dto;

import java.math.BigDecimal;

public record ReporteProductoResponse(
        Long productoId,
        String nombreProducto,
        Long cantidadVendida,
        BigDecimal montoTotal
) {
}
