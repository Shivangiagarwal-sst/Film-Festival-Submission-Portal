package edu.sst.filmfestivalsubmissionportal.service.impl;

import edu.sst.filmfestivalsubmissionportal.dto.*;
import edu.sst.filmfestivalsubmissionportal.entity.FilmmakerProfile;
import edu.sst.filmfestivalsubmissionportal.repository.FilmmakerProfileRepository;
import edu.sst.filmfestivalsubmissionportal.service.FilmmakerProfileService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import java.util.*;

@Service
@Transactional
public class FilmmakerProfileServiceImpl implements FilmmakerProfileService {
    private final FilmmakerProfileRepository repo;

    public FilmmakerProfileServiceImpl(FilmmakerProfileRepository repo) {
        this.repo = repo;
    }

    public FilmmakerProfileResponse create(FilmmakerProfileCreateRequest r) {
        emailAvailable(r.email(), null);
        FilmmakerProfile p = new FilmmakerProfile();
        p.setName(r.name().trim());
        p.setEmail(r.email().trim());
        p.setBio(r.bio());
        p.setTags(r.tags());
        return dto(repo.save(p));
    }

    @Transactional(readOnly = true)
    public List<FilmmakerProfileResponse> findAll() {
        return repo.findAll().stream().map(this::dto).toList();
    }

    @Transactional(readOnly = true)
    public FilmmakerProfileResponse findById(Long id) {
        return dto(profile(id));
    }

    public FilmmakerProfileResponse replace(Long id, FilmmakerProfileReplaceRequest r) {
        FilmmakerProfile p = profile(id);
        emailAvailable(r.email(), id);
        p.setName(r.name().trim());
        p.setEmail(r.email().trim());
        p.setBio(r.bio());
        p.setTags(r.tags());
        return dto(repo.save(p));
    }

    public FilmmakerProfileResponse patch(Long id, FilmmakerProfilePatchRequest r) {
        FilmmakerProfile p = profile(id);
        if (r.name() != null) {
            if (r.name().isBlank())
                bad("Name must not be blank");
            p.setName(r.name().trim());
        }
        if (r.email() != null) {
            if (r.email().isBlank())
                bad("Email must not be blank");
            emailAvailable(r.email(), id);
            p.setEmail(r.email().trim());
        }
        if (r.bio() != null)
            p.setBio(r.bio());
        if (r.tags() != null)
            p.setTags(r.tags());
        return dto(repo.save(p));
    }

    @Transactional(readOnly = true)
    public List<FilmmakerProfileResponse> searchByTag(String tag) {
        if (tag == null || tag.isBlank())
            bad("Tag must not be blank");
        return repo.findDistinctByTag(tag.trim()).stream().map(this::dto).toList();
    }

    private FilmmakerProfile profile(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Filmmaker profile not found"));
    }

    private void emailAvailable(String email, Long current) {
        repo.findByEmailIgnoreCase(email.trim()).ifPresent(p -> {
            if (!Objects.equals(p.getId(), current))
                throw new ResponseStatusException(HttpStatus.CONFLICT, "Contact email already exists");
        });
    }

    private FilmmakerProfileResponse dto(FilmmakerProfile p) {
        return new FilmmakerProfileResponse(p.getId(), p.getName(), p.getEmail(), p.getBio(), List.copyOf(p.getTags()));
    }

    private void bad(String m) {
        throw new ResponseStatusException(HttpStatus.BAD_REQUEST, m);
    }
}
