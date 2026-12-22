package edu.sst.campusequipmentlending.service;
import edu.sst.campusequipmentlending.dto.*; import edu.sst.campusequipmentlending.entity.*; import edu.sst.campusequipmentlending.repository.*; import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional; import java.util.*;
@Service @Transactional
public class LendingDeskProfileService {
 private final LendingDeskProfileRepository repo; public LendingDeskProfileService(LendingDeskProfileRepository repo){this.repo=repo;}
 private LendingDeskProfile get(Long id){return repo.findById(id).orElseThrow(()->new NoSuchElementException("Profile not found: "+id));}
 private LendingDeskProfileResponse dto(LendingDeskProfile p){return new LendingDeskProfileResponse(p.getId(),p.getName(),p.getEmail(),p.getEquipmentSummary(),Set.copyOf(p.getTags()));}
 private void apply(LendingDeskProfile p,String n,String e,String s,Set<String> t){if(n==null||n.isBlank()||e==null||!e.matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$")||s==null||s.isBlank()||t==null||t.isEmpty()||t.stream().anyMatch(x->x==null||x.isBlank()))throw new IllegalArgumentException("Invalid profile fields"); repo.findByEmailIgnoreCase(e).filter(x->!Objects.equals(x.getId(),p.getId())).ifPresent(x->{throw new IllegalStateException("Contact email already exists");}); p.setName(n);p.setEmail(e);p.setEquipmentSummary(s);p.setTags(t);}
 public LendingDeskProfileResponse create(LendingDeskProfileCreateRequest r){LendingDeskProfile p=new LendingDeskProfile();apply(p,r.name(),r.email(),r.equipmentSummary(),r.tags());return dto(repo.save(p));}
 @Transactional(readOnly=true) public List<LendingDeskProfileResponse> findAll(){return repo.findAll().stream().map(this::dto).toList();}
 @Transactional(readOnly=true) public LendingDeskProfileResponse findById(Long id){return dto(get(id));}
 public LendingDeskProfileResponse replace(Long id,LendingDeskProfileReplaceRequest r){LendingDeskProfile p=get(id);apply(p,r.name(),r.email(),r.equipmentSummary(),r.tags());return dto(repo.save(p));}
 public LendingDeskProfileResponse patch(Long id,LendingDeskProfilePatchRequest r){LendingDeskProfile p=get(id);apply(p,r.name()==null?p.getName():r.name(),r.email()==null?p.getEmail():r.email(),r.equipmentSummary()==null?p.getEquipmentSummary():r.equipmentSummary(),r.tags()==null?p.getTags():r.tags());return dto(repo.save(p));}
 @Transactional(readOnly=true) public List<LendingDeskProfileResponse> searchByTag(String tag){if(tag==null||tag.isBlank())throw new IllegalArgumentException("tag required");return repo.findDistinctByTag(tag.trim()).stream().map(this::dto).toList();}
}
