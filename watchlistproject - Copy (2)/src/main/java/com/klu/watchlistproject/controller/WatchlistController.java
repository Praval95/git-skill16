package com.klu.watchlistproject.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;

import java.util.*;

@RestController
@RequestMapping("/watchlist")
public class WatchlistController {

    private List<Movie> movies = new ArrayList<>();
    private int idCounter = 400;

    // ADD MOVIE
    @PostMapping
    public ResponseEntity<Movie> addMovie(@RequestBody Movie m) {
        m.setId(++idCounter);
        m.setWatched(false);
        m.setRating(null);
        m.setNotes(null);
        movies.add(m);
        return new ResponseEntity<>(m, HttpStatus.CREATED);
    }

    // GET ALL MOVIES
    @GetMapping
    public List<Movie> getAll(@RequestParam(required = false) Boolean watched) {
        if (watched == null) return movies;

        List<Movie> result = new ArrayList<>();
        for (Movie m : movies) {
            if (m.isWatched() == watched) {
                result.add(m);
            }
        }
        return result;
    }

    // GET BY ID
    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable int id) {
        for (Movie m : movies) {
            if (m.getId() == id) {
                return ResponseEntity.ok(m);
            }
        }
        return ResponseEntity.status(404).body("Movie not found");
    }

    // UPDATE MOVIE
    @PutMapping("/{id}")
    public ResponseEntity<?> updateMovie(@PathVariable int id,
                                         @RequestBody Movie newMovie) {
        for (Movie m : movies) {
            if (m.getId() == id) {
                m.setWatched(newMovie.isWatched());
                m.setRating(newMovie.getRating());
                m.setNotes(newMovie.getNotes());
                return ResponseEntity.ok(m);
            }
        }
        return ResponseEntity.status(404).body("Movie not found");
    }

    // DELETE MOVIE
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteMovie(@PathVariable int id) {
        Iterator<Movie> it = movies.iterator();
        while (it.hasNext()) {
            if (it.next().getId() == id) {
                it.remove();
                return ResponseEntity.ok("Movie deleted successfully");
            }
        }
        return ResponseEntity.status(404).body("Movie not found");
    }

    // SEARCH
    @GetMapping("/search")
    public List<Movie> search(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String genre,
            @RequestParam(required = false) Boolean watched,
            @RequestParam(required = false) Integer minRating) {

        List<Movie> result = new ArrayList<>();

        for (Movie m : movies) {
            boolean matchName =
                    (name == null || m.getMovieName().toLowerCase().contains(name.toLowerCase()));
            boolean matchGenre =
                    (genre == null || m.getGenre().equalsIgnoreCase(genre));
            boolean matchWatched =
                    (watched == null || m.isWatched() == watched);
            boolean matchRating =
                    (minRating == null || (m.getRating() != null && m.getRating() >= minRating));

            if (matchName && matchGenre && matchWatched && matchRating) {
                result.add(m);
            }
        }
        return result;
    }
}

/* ===== MODEL CLASS ===== */
class Movie {

    private int id;
    private String movieName;
    private String genre;
    private boolean watched;
    private Integer rating; // 1–5
    private String notes;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getMovieName() { return movieName; }
    public void setMovieName(String movieName) { this.movieName = movieName; }

    public String getGenre() { return genre; }
    public void setGenre(String genre) { this.genre = genre; }

    public boolean isWatched() { return watched; }
    public void setWatched(boolean watched) { this.watched = watched; }

    public Integer getRating() { return rating; }
    public void setRating(Integer rating) { this.rating = rating; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
}
