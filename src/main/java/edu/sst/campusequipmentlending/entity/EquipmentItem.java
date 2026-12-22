package edu.sst.campusequipmentlending.entity;
import jakarta.persistence.*; import java.util.*;
@Entity @Table(name="equipment_items")
public class EquipmentItem {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false) private String assetName;
 @Column(nullable=false,length=2000) private String description;
 @ElementCollection(fetch=FetchType.EAGER) @CollectionTable(name="item_tags",joinColumns=@JoinColumn(name="item_id")) @Column(name="tag",nullable=false) private Set<String> tags=new LinkedHashSet<>();
 @ManyToOne(optional=false,fetch=FetchType.LAZY) @JoinColumn(name="owner_id",nullable=false) private LendingDeskProfile owner;
 public EquipmentItem(){} public Long getId(){return id;} public void setId(Long v){id=v;} public String getAssetName(){return assetName;} public void setAssetName(String v){assetName=v;} public String getDescription(){return description;} public void setDescription(String v){description=v;} public Set<String> getTags(){return tags;} public void setTags(Set<String> v){tags=v==null?new LinkedHashSet<>():new LinkedHashSet<>(v);} public LendingDeskProfile getOwner(){return owner;} public void setOwner(LendingDeskProfile v){owner=v;}
}
