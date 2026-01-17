package com.url.shortener;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class ShortenerApplicationTests {

	@Autowired
    private MockMvc mockMvc;

    @Test
    void sameUrlShouldReturnSameShortUrl() throws Exception {

        String url = "https://www.netflix.com/watch?v=abc";

        String first =
                mockMvc.perform(post("/api/shorten")
                                .param("url", url))
                        .andExpect(status().isOk())
                        .andReturn()
                        .getResponse()
                        .getContentAsString();

        String second =
                mockMvc.perform(post("/api/shorten")
                                .param("url", url))
                        .andExpect(status().isOk())
                        .andReturn()
                        .getResponse()
                        .getContentAsString();

        org.assertj.core.api.Assertions.assertThat(second)
                .isEqualTo(first);
    }

    @Test
    void differentUrlsShouldReturnDifferentShortUrls() throws Exception {

        String r1 = mockMvc.perform(post("/api/shorten")
                                .param("url", "https://unacademy.com/course/java"))
                        .andReturn()
                        .getResponse()
                        .getContentAsString();

        String r2 = mockMvc.perform(post("/api/shorten")
                                .param("url", "https://goal.org/wiki/URL"))
                        .andReturn()
                        .getResponse()
                        .getContentAsString();

        org.assertj.core.api.Assertions.assertThat(r1)
                .isNotEqualTo(r2);
    }
    
    @Test
    void redirectShouldSend301WithLocationHeader() throws Exception {

        String longUrl = "https://stackoverflow.com/questions";
        String response =mockMvc.perform(post("/api/shorten")
                                .param("url", longUrl))
                        .andReturn()
                        .getResponse()
                        .getContentAsString();

        String code = response.split("iab.ly/")[1]
                .replace("\"", "")
                .replace("}", "");

        mockMvc.perform(get("/api/" + code))
                .andExpect(status().isMovedPermanently())
                .andExpect(header().string("Location", longUrl));
    }
    
    @Test
    void shouldReturnTop3Domains() throws Exception {

        // Udemy - 4
        mockMvc.perform(post("/api/shorten")
                .param("url", "https://udemy.com/course/1"));
        mockMvc.perform(post("/api/shorten")
                .param("url", "https://udemy.com/2"));
        mockMvc.perform(post("/api/shorten")
                .param("url", "https://udemy.com/3"));
        mockMvc.perform(post("/api/shorten")
                .param("url", "https://udemy.com/4"));

        // YouTube - 3
        mockMvc.perform(post("/api/shorten")
                .param("url", "https://youtube.com/watch?v=1"));
        mockMvc.perform(post("/api/shorten")
                .param("url", "https://youtube.com/watch?v=2"));
        mockMvc.perform(post("/api/shorten")
                .param("url", "https://youtube.com/watch?v=3"));

        // Wikipedia - 2
        mockMvc.perform(post("/api/shorten")
                .param("url", "https://wikipedia.com/wiki/URL"));
        mockMvc.perform(post("/api/shorten")
                .param("url", "https://wikipedia.com/wiki/URL1"));

        mockMvc.perform(get("/api/top-domains"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.['udemy.com']").value(4))
                .andExpect(jsonPath("$.['youtube.com']").value(3))
                .andExpect(jsonPath("$.['wikipedia.com']").value(2));
    }
}
