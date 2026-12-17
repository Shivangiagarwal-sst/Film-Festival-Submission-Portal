package edu.sst.filmfestivalsubmissionportal;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
@SpringBootTest @AutoConfigureMockMvc @ActiveProfiles("test") class Lab02ApiIntegrationTest {
    @Autowired MockMvc mvc;
    @Test void profileAndEntryWorkflow() throws Exception {
        mvc.perform(post("/api/profiles").contentType("application/json").content("{\"name\":\"Mira Sen\",\"email\":\"mira@example.test\",\"bio\":\"Independent documentary filmmaker\",\"tags\":[\"documentary\"]}" )).andExpect(status().isCreated()).andExpect(jsonPath("$.id").exists());
        mvc.perform(get("/api/profiles/search?tag=DOCUMENTARY")).andExpect(status().isOk()).andExpect(jsonPath("$[0].name").value("Mira Sen"));
        mvc.perform(post("/api/listings").contentType("application/json").content("{\"title\":\"Night Market\",\"synopsis\":\"Short documentary about an evening market\",\"tags\":[\"short-film\"],\"ownerId\":1}" )).andExpect(status().isCreated()).andExpect(jsonPath("$.ownerId").value(1));
        mvc.perform(get("/api/listings/search?tag=SHORT-FILM")).andExpect(status().isOk()).andExpect(jsonPath("$[0].title").value("Night Market"));
        mvc.perform(get("/api/listings/by-owner/1")).andExpect(status().isOk()).andExpect(jsonPath("$[0].title").value("Night Market"));
        mvc.perform(patch("/api/profiles/1").contentType("application/json").content("{\"bio\":\"Updated bio\"}" )).andExpect(status().isOk()).andExpect(jsonPath("$.name").value("Mira Sen")).andExpect(jsonPath("$.bio").value("Updated bio"));
    }
}
