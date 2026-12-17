package edu.sst.filmfestivalsubmissionportal.dto;
import jakarta.validation.constraints.*;
import java.util.List;
public record FilmEntryPatchRequest(@Size(max=180) String title,@Size(max=3000) String synopsis,List<@NotBlank @Size(max=80) String> tags,@Positive Long ownerId) {
}
