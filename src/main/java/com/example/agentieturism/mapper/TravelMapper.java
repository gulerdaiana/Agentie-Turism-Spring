package com.example.agentieturism.mapper;


import com.example.agentieturism.dto.TravelPackageDTO;
import com.example.agentieturism.model.TravelPackage;
import org.springframework.stereotype.Component;
@Component
public class TravelMapper {

    public TravelPackageDTO toDTO(TravelPackage entity) {
        if (entity == null) return null;

        TravelPackageDTO dto = new TravelPackageDTO();
        dto.setId(entity.getId());
        dto.setDestinatie(entity.getDestinatie());
        dto.setTara(entity.getTara());
        dto.setHotelName(entity.getHotelName());
        dto.setPret(entity.getPret());
        dto.setLocuriDisponibile(entity.getLocuriDisponibile());
        return dto;
    }

    public TravelPackage toEntity(TravelPackageDTO dto) {
        if (dto == null) return null;

        TravelPackage entity = new TravelPackage();
        entity.setId(dto.getId());
        entity.setDestinatie(dto.getDestinatie());
        entity.setTara(dto.getTara());
        entity.setHotelName(dto.getHotelName());
        entity.setPret(dto.getPret());
        entity.setLocuriDisponibile(dto.getLocuriDisponibile());
        return entity;
    }
}