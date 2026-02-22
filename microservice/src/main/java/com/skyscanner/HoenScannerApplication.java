package com.skyscanner;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.skyscanner.model.SearchResult;
import com.skyscanner.resources.SearchResource;
import com.skyscanner.service.SearchService;
import io.dropwizard.Application;
import io.dropwizard.setup.Environment;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class HoenScannerApplication extends Application<HoenScannerConfiguration> {

    public static void main(String[] args) throws Exception {
        new HoenScannerApplication().run(args);
    }

    @Override
    public void run(HoenScannerConfiguration configuration,
                    Environment environment) throws Exception {

        ObjectMapper mapper = new ObjectMapper();

        List<SearchResult> carResults = Arrays.asList(
                mapper.readValue(
                        getClass().getClassLoader().getResource("rental_cars.json"),
                        SearchResult[].class
                )
        );

        List<SearchResult> hotelResults = Arrays.asList(
                mapper.readValue(
                        getClass().getClassLoader().getResource("hotels.json"),
                        SearchResult[].class
                )
        );

        List<SearchResult> allResults = new ArrayList<>();
        allResults.addAll(carResults);
        allResults.addAll(hotelResults);

        SearchService service = new SearchService(allResults);

        environment.jersey().register(new SearchResource(service));
    }
}
