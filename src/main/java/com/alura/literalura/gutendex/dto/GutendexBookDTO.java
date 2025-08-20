package com.alura.literalura.gutendex.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

public class GutendexBookDTO {
    private String title;
    private java.util.List<GutendexPersonDTO> authors;
    private java.util.List<String> languages;

    @JsonProperty("download_count")
    private Integer downloadCount;

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public java.util.List<GutendexPersonDTO> getAuthors() { return authors; }
    public void setAuthors(java.util.List<GutendexPersonDTO> authors) { this.authors = authors; }

    public java.util.List<String> getLanguages() { return languages; }
    public void setLanguages(java.util.List<String> languages) { this.languages = languages; }

    public Integer getDownloadCount() { return downloadCount; }
    public void setDownloadCount(Integer downloadCount) { this.downloadCount = downloadCount; }
}
