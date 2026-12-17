package edu.sst.filmfestivalsubmissionportal.repository;

import edu.sst.filmfestivalsubmissionportal.entity.FilmEntry;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import java.util.*;

public interface FilmEntryRepository extends JpaRepository<FilmEntry, Long> {
    @Query("select distinct e from FilmEntry e join e.tags t where lower(t)=lower(:tag)")
    List<FilmEntry> findDistinctByTag(@Param("tag") String tag);

    List<FilmEntry> findByOwner_Id(Long ownerId);
}
