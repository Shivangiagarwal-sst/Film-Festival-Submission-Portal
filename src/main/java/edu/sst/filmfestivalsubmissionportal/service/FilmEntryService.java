package edu.sst.filmfestivalsubmissionportal.service;

import edu.sst.filmfestivalsubmissionportal.dto.*;
import java.util.List;

public interface FilmEntryService {
    FilmEntryResponse create(FilmEntryCreateRequest r);

    List<FilmEntryResponse> findAll();

    FilmEntryResponse findById(Long id);

    FilmEntryResponse replace(Long id, FilmEntryReplaceRequest r);

    FilmEntryResponse patch(Long id, FilmEntryPatchRequest r);

    List<FilmEntryResponse> searchByTag(String tag);

    List<FilmEntryResponse> findByOwnerId(Long ownerId);
}
