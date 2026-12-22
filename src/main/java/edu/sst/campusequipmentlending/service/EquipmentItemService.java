package edu.sst.campusequipmentlending.service;
import edu.sst.campusequipmentlending.dto.*; import edu.sst.campusequipmentlending.entity.*; import edu.sst.campusequipmentlending.repository.*; import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional; import java.util.*;
@Service @Transactional
public class EquipmentItemService {
 private final EquipmentItemRepository repo; private final LendingDeskProfileRepository owners; public EquipmentItemService(EquipmentItemRepository repo,LendingDeskProfileRepository owners){this.repo=repo;this.owners=owners;}
 private LendingDeskProfile owner(Long id){return owners.findById(id).orElseThrow(()->new NoSuchElementException("Owner not found: "+id));} private EquipmentItem get(Long id){return repo.findById(id).orElseThrow(()->new NoSuchElementException("Listing not found: "+id));}
 private EquipmentItemResponse dto(EquipmentItem i){return new EquipmentItemResponse(i.getId(),i.getAssetName(),i.getDescription(),Set.copyOf(i.getTags()),i.getOwner().getId(),i.getOwner().getName());}
 private void apply(EquipmentItem i,String n,String d,Set<String> t,Long o){if(n==null||n.isBlank()||d==null||d.isBlank()||t==null||t.isEmpty()||t.stream().anyMatch(x->x==null||x.isBlank())||o==null)throw new IllegalArgumentException("Invalid listing fields");i.setAssetName(n);i.setDescription(d);i.setTags(t);i.setOwner(owner(o));}
 public EquipmentItemResponse create(EquipmentItemCreateRequest r){EquipmentItem i=new EquipmentItem();apply(i,r.assetName(),r.description(),r.tags(),r.ownerId());return dto(repo.save(i));}
 @Transactional(readOnly=true) public List<EquipmentItemResponse> findAll(){return repo.findAll().stream().map(this::dto).toList();} @Transactional(readOnly=true) public EquipmentItemResponse findById(Long id){return dto(get(id));}
 public EquipmentItemResponse replace(Long id,EquipmentItemReplaceRequest r){EquipmentItem i=get(id);apply(i,r.assetName(),r.description(),r.tags(),r.ownerId());return dto(repo.save(i));}
 public EquipmentItemResponse patch(Long id,EquipmentItemPatchRequest r){EquipmentItem i=get(id);apply(i,r.assetName()==null?i.getAssetName():r.assetName(),r.description()==null?i.getDescription():r.description(),r.tags()==null?i.getTags():r.tags(),r.ownerId()==null?i.getOwner().getId():r.ownerId());return dto(repo.save(i));}
 @Transactional(readOnly=true) public List<EquipmentItemResponse> searchByTag(String tag){if(tag==null||tag.isBlank())throw new IllegalArgumentException("tag required");return repo.findDistinctByTag(tag.trim()).stream().map(this::dto).toList();} @Transactional(readOnly=true) public List<EquipmentItemResponse> findByOwnerId(Long id){owner(id);return repo.findByOwner_Id(id).stream().map(this::dto).toList();}
}
