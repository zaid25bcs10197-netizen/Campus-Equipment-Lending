package edu.sst.campusequipmentlending.dto;
import java.util.Set;
public record LendingDeskProfilePatchRequest(String name,String email,String equipmentSummary,Set<String> tags) {}
