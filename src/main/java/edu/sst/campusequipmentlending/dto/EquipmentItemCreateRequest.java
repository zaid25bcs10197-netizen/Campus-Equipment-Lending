package edu.sst.campusequipmentlending.dto;
import jakarta.validation.constraints.*; import java.util.Set;
public record EquipmentItemCreateRequest(@NotBlank String assetName,@NotBlank String description,@NotEmpty Set<@NotBlank String> tags,@NotNull Long ownerId) {}
