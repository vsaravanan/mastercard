package com.hackerrank.api.controller;

import com.hackerrank.api.entity.GeoCode;
import com.hackerrank.api.repository.GeoCodeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/redis")
public class GeoCodeController {

    @Autowired
    private GeoCodeRepository geocodeRepository;

    @Autowired
    public GeoCodeController(GeoCodeRepository geocodeRepository) {
        this.geocodeRepository = geocodeRepository;
    }

    //create geocode
    @PostMapping("/geocode")
    public ResponseEntity<GeoCode> createGeocode(@RequestBody GeoCode geocode) {
        try {
            GeoCode _tutorial = geocodeRepository.save(geocode);
            return new ResponseEntity<>(_tutorial, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/geocode")
    public ResponseEntity<List<GeoCode>> getGeocodes() {

        try {
            List<GeoCode> geoCodes = geocodeRepository.findAll();

            if (geoCodes.isEmpty()) {
                return new ResponseEntity<>(HttpStatus.NO_CONTENT);
            }

            return new ResponseEntity<>(geoCodes, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/geocode/{country}/{city}")
    public ResponseEntity<GeoCode> getGeocode(@PathVariable String country, @PathVariable String city) {

        GeoCode geoCode = geocodeRepository.findByCountryAndCity(country, city);

        if (geoCode != null) {
            return new ResponseEntity<>(geoCode, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}