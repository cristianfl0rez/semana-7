package com.tienda.ventas.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

public record VentaRequest(
        @Valid
        @NotEmpty(message = "Debes agregar al menos un item")
        List<ItemVentaRequest> items
) {
}
