package edu.sst.campusequipmentlending.repository;
import edu.sst.campusequipmentlending.entity.LendingDeskProfile; import org.springframework.data.jpa.repository.*; import org.springframework.data.repository.query.Param; import java.util.*;
public interface LendingDeskProfileRepository extends JpaRepository<LendingDeskProfile,Long> {
 Optional<LendingDeskProfile> findByEmailIgnoreCase(String email);
 @Query("select distinct p from LendingDeskProfile p join p.tags t where lower(t)=lower(:tag)") List<LendingDeskProfile> findDistinctByTag(@Param("tag") String tag);
}
