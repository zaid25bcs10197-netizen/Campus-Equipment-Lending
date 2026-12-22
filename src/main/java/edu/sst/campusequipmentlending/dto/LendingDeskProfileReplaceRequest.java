package edu.sst.campusequipmentlending.dto;
import jakarta.validation.constraints.*; import java.util.Set;
public record LendingDeskProfileReplaceRequest(@NotBlank String name,@NotBlank @Email String email,@NotBlank String equipmentSummary,@NotEmpty Set<@NotBlank String> tags) {}
