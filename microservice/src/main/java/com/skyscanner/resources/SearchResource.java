package com.skyscanner.resources;

import com.skyscanner.model.Search;
import com.skyscanner.model.SearchResult;
import com.skyscanner.service.SearchService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;

import java.util.List;

@Path("/search")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class SearchResource {

    private final SearchService service;

    public SearchResource(SearchService service) {
        this.service = service;
    }

    @POST
    public List<SearchResult> search(@NotNull @Valid Search search) {
        return service.searchByCity(search.getCity());
    }
}
