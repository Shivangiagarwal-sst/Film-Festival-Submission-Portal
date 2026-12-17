package edu.sst.filmfestivalsubmissionportal.service;

import edu.sst.filmfestivalsubmissionportal.dto.*;
import java.util.List;

public interface FilmmakerProfileService {
    FilmmakerProfileResponse create(FilmmakerProfileCreateRequest r);

    List<FilmmakerProfileResponse> findAll();

    FilmmakerProfileResponse findById(Long id);

    FilmmakerProfileResponse replace(Long id, FilmmakerProfileReplaceRequest r);

    FilmmakerProfileResponse patch(Long id, FilmmakerProfilePatchRequest r);

    List<FilmmakerProfileResponse> searchByTag(String tag);
}
