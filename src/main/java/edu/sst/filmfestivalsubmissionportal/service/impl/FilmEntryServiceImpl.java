package edu.sst.filmfestivalsubmissionportal.service.impl;

import edu.sst.filmfestivalsubmissionportal.dto.*;
import edu.sst.filmfestivalsubmissionportal.entity.*;
import edu.sst.filmfestivalsubmissionportal.repository.*;
import edu.sst.filmfestivalsubmissionportal.service.FilmEntryService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import java.util.*;

@Service
@Transactional
public class FilmEntryServiceImpl implements FilmEntryService {
    private final FilmEntryRepository entries;
    private final FilmmakerProfileRepository profiles;

    public FilmEntryServiceImpl(FilmEntryRepository e, FilmmakerProfileRepository p) {
        entries = e;
        profiles = p;
    }

    public FilmEntryResponse create(FilmEntryCreateRequest r) {
        FilmEntry e = new FilmEntry();
        e.setTitle(r.title().trim());
        e.setSynopsis(r.synopsis().trim());
        e.setTags(r.tags());
        e.setOwner(owner(r.ownerId()));
        return dto(entries.save(e));
    }

    @Transactional(readOnly = true)
    public List<FilmEntryResponse> findAll() {
        return entries.findAll().stream().map(this::dto).toList();
    }

    @Transactional(readOnly = true)
    public FilmEntryResponse findById(Long id) {
        return dto(entry(id));
    }

    public FilmEntryResponse replace(Long id, FilmEntryReplaceRequest r) {
        FilmEntry e = entry(id);
        e.setTitle(r.title().trim());
        e.setSynopsis(r.synopsis().trim());
        e.setTags(r.tags());
        e.setOwner(owner(r.ownerId()));
        return dto(entries.save(e));
    }

    public FilmEntryResponse patch(Long id, FilmEntryPatchRequest r) {
        FilmEntry e = entry(id);
        if (r.title() != null) {
            if (r.title().isBlank())
                bad("Title must not be blank");
            e.setTitle(r.title().trim());
        }
        if (r.synopsis() != null) {
            if (r.synopsis().isBlank())
                bad("Synopsis must not be blank");
            e.setSynopsis(r.synopsis().trim());
        }
        if (r.tags() != null)
            e.setTags(r.tags());
        if (r.ownerId() != null)
            e.setOwner(owner(r.ownerId()));
        return dto(entries.save(e));
    }

    @Transactional(readOnly = true)
    public List<FilmEntryResponse> searchByTag(String tag) {
        if (tag == null || tag.isBlank())
            bad("Tag must not be blank");
        return entries.findDistinctByTag(tag.trim()).stream().map(this::dto).toList();
    }

    @Transactional(readOnly = true)
    public List<FilmEntryResponse> findByOwnerId(Long id) {
        owner(id);
        return entries.findByOwner_Id(id).stream().map(this::dto).toList();
    }

    private FilmEntry entry(Long id) {
        return entries.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Film entry not found"));
    }

    private FilmmakerProfile owner(Long id) {
        return profiles.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Filmmaker profile not found"));
    }

    private FilmEntryResponse dto(FilmEntry e) {
        return new FilmEntryResponse(e.getId(), e.getTitle(), e.getSynopsis(), List.copyOf(e.getTags()),
                e.getOwner().getId(), e.getOwner().getName());
    }

    private void bad(String m) {
        throw new ResponseStatusException(HttpStatus.BAD_REQUEST, m);
    }
}
