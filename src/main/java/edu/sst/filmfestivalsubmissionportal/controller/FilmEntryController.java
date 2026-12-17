package edu.sst.filmfestivalsubmissionportal.controller;

import edu.sst.filmfestivalsubmissionportal.dto.*;
import edu.sst.filmfestivalsubmissionportal.service.FilmEntryService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/listings")
public class FilmEntryController {
    private final FilmEntryService service;

    public FilmEntryController(FilmEntryService s) {
        service = s;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public FilmEntryResponse create(@Valid @RequestBody FilmEntryCreateRequest r) {
        return service.create(r);
    }

    @GetMapping
    public List<FilmEntryResponse> findAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public FilmEntryResponse findById(@PathVariable Long id) {
        return service.findById(id);
    }

    @PutMapping("/{id}")
    public FilmEntryResponse replace(@PathVariable Long id, @Valid @RequestBody FilmEntryReplaceRequest r) {
        return service.replace(id, r);
    }

    @PatchMapping("/{id}")
    public FilmEntryResponse patch(@PathVariable Long id, @Valid @RequestBody FilmEntryPatchRequest r) {
        return service.patch(id, r);
    }

    @GetMapping("/search")
    public List<FilmEntryResponse> searchByTag(@RequestParam String tag) {
        return service.searchByTag(tag);
    }

    @GetMapping("/by-owner/{ownerId}")
    public List<FilmEntryResponse> findByOwnerId(@PathVariable Long ownerId) {
        return service.findByOwnerId(ownerId);
    }
}
