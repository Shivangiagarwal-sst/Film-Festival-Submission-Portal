package edu.sst.filmfestivalsubmissionportal.dto;

import jakarta.validation.constraints.*;
import java.util.List;

public record FilmEntryReplaceRequest(@NotBlank @Size(max = 180) String title,
        @NotBlank @Size(max = 3000) String synopsis, List<@NotBlank @Size(max = 80) String> tags,
        @NotNull @Positive Long ownerId) {
}
