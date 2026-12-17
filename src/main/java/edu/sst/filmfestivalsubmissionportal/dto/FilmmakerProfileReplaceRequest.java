package edu.sst.filmfestivalsubmissionportal.dto;

import jakarta.validation.constraints.*;
import java.util.List;

public record FilmmakerProfileReplaceRequest(@NotBlank @Size(max = 120) String name,
        @NotBlank @Email @Size(max = 180) String email, @Size(max = 2000) String bio,
        List<@NotBlank @Size(max = 80) String> tags) {
}
