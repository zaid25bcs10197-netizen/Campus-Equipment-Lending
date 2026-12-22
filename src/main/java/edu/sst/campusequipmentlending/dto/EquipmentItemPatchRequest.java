package edu.sst.campusequipmentlending.dto;
import java.util.Set;
public record EquipmentItemPatchRequest(String assetName,String description,Set<String> tags,Long ownerId) {}
