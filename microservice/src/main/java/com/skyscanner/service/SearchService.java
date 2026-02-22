package com.skyscanner.service;

import com.skyscanner.model.SearchResult;

import java.util.List;
import java.util.stream.Collectors;

public class SearchService {

    private final List<SearchResult> results;

    public SearchService(List<SearchResult> results) {
        this.results = results;
    }

    public List<SearchResult> searchByCity(String city) {
        return results.stream()
                .filter(r -> r.getCity().equalsIgnoreCase(city))
                .collect(Collectors.toList());
    }
}
