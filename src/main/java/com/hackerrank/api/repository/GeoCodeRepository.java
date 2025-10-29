package com.hackerrank.api.repository;

import com.hackerrank.api.entity.GeoCode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class GeoCodeRepository {

    private static final String KEY_PAT = "*_*";

    @Autowired
    private RedisTemplate<String, Object> redisTemplate;


    public GeoCode save(GeoCode geocode) {
        System.out.println("Saving GeoCode: " + geocode);
        String key = geocode.getRedisKey();
        redisTemplate.opsForValue().set(key, geocode);
        System.out.println("Saved successfully with key: " + key);
        return geocode;
    }

    public GeoCode findByCountryAndCity(String country, String city) {
        String key = country + "_" + city;
        System.out.println("Looking for key: " + key);
        GeoCode result = (GeoCode) redisTemplate.opsForValue().get(key);
        System.out.println("Found: " + result);
        return result;
    }

    public List<GeoCode> findAll() {
        List<GeoCode> geoCodeList = new ArrayList<>();
        Set<String> keys = redisTemplate.keys(KEY_PAT);
        System.out.println("Found keys: " + keys);

        if (!Objects.requireNonNullElse(keys, Collections.emptyList()).isEmpty()) {
            for (String key : keys) {
                GeoCode geoCode = (GeoCode) redisTemplate.opsForValue().get(key);
                System.out.println("Retrieved from key " + key + ": " + geoCode);
                if (geoCode != null) {
                    geoCodeList.add(geoCode);
                }
            }
        }
        System.out.println("Total geocodes found: " + geoCodeList.size());
        return geoCodeList;
    }
}