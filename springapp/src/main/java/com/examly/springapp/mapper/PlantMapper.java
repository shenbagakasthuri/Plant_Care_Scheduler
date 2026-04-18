package com.examly.springapp.mapper;

import com.examly.springapp.dto.PlantDTO;
import com.examly.springapp.model.Plant;

import java.time.LocalDateTime;

public class PlantMapper {

    // Entity → DTO
    public static PlantDTO toDTO(Plant plant) {
        if (plant == null) return null;

        String formattedWatering = plant.getWateringFrequency() + " days";

        return new PlantDTO(
                plant.getId(),
                plant.getPlantName(),
                formattedWatering,
                plant.getSunlightHours(),
                plant.getFertilizingFrequency(),
                plant.getLastWateredDate(),
                plant.getNickname(),
                plant.getLocation(),
                plant.getAcquisitionDate(),
                plant.getCurrentHeightCm(),
                plant.getCurrentWidthCm(),
                plant.getPotSize(),
                plant.getSoilType(),
                plant.getLastFertilizedDate(),
                plant.getLastPrunedDate(),
                plant.getLastRepottedDate(),
                plant.getHealthStatus(),
                plant.getNotes(),
                plant.getActive()
        );
    }

   // DTO → Entity
public static Plant toEntity(PlantDTO dto) {
if (dto == null) return null;

Plant plant = new Plant();
plant.setId(dto.getId());
plant.setPlantName(dto.getName());

// Convert watering frequency back to integer
if (dto.getWateringFrequency() != null) {
String numeric = dto.getWateringFrequency().replaceAll("\\D", "");
plant.setWateringFrequency(numeric.isEmpty() ? 0 : Integer.parseInt(numeric));
}

plant.setSunlightHours(dto.getSunlightHours());
plant.setFertilizingFrequency(dto.getFertilizingFrequency());
plant.setLastWateredDate(dto.getLastWateredDate());

// Optional fields
plant.setNickname(dto.getNickname());
plant.setLocation(dto.getLocation());
plant.setAcquisitionDate(dto.getAcquisitionDate());
plant.setCurrentHeightCm(dto.getCurrentHeightCm());
plant.setCurrentWidthCm(dto.getCurrentWidthCm());
plant.setPotSize(dto.getPotSize());
plant.setSoilType(dto.getSoilType());
plant.setLastFertilizedDate(dto.getLastFertilizedDate());
plant.setLastPrunedDate(dto.getLastPrunedDate());
plant.setLastRepottedDate(dto.getLastRepottedDate());
plant.setHealthStatus(dto.getHealthStatus());
plant.setNotes(dto.getNotes());
plant.setActive(dto.getActive() != null ? dto.getActive() : true);

return plant;
}
}