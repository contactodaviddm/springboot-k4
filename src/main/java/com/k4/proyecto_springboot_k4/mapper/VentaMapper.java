package com.k4.proyecto_springboot_k4.mapper;

import com.k4.proyecto_springboot_k4.dto.request.VentaRequestDto;
import com.k4.proyecto_springboot_k4.dto.response.VentaResponseDto;
import com.k4.proyecto_springboot_k4.model.Venta;
import org.springframework.stereotype.Component;

@Component
public class VentaMapper {
    public Venta dtoToEntity(VentaRequestDto dto) {
        if (dto == null) return null;
        Venta v = new Venta();
        v.setCliente(dto.cliente());
        v.setVueltos(dto.vueltos());
        v.setCliente(dto.cliente());
        return v;
    }

    public VentaResponseDto entityToDto(Venta venta) {
        if (venta == null) return null;
        return new VentaResponseDto(venta.getId(),
                venta.getTotal(), venta.getCliente(),
                venta.getVueltos());
    }

    public void updateEntityFromDto(VentaResponseDto dto, Venta v) {
        if (dto == null || v == null) return;
        v.setCliente(dto.cliente());
        v.setVueltos(dto.vueltos());
        v.setCliente(dto.cliente());
    }
}
