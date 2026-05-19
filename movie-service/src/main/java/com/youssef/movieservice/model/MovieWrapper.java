package com.youssef.movieservice.model;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class MovieWrapper {

    private Integer id;
    private String title;
    private String director;
    private String mainActor;
    private String country;
    private String language;

    public MovieWrapper(Integer id, String title, String director, String mainActor, String country, String language) {
        this.id = id;
        this.title = title;
        this.director = director;
        this.mainActor = mainActor;
        this.country = country;
        this.language = language;
    }
}
