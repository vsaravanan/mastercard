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
        String key = geocode.getRedisKey();
        redisTemplate.opsForValue().set(key, geocode);
        return geocode;
    }

    public GeoCode findByCountryAndCity(String country, String city) {
        String key = country + "_" + city;
        return (GeoCode) redisTemplate.opsForValue().get(key);
    }

    public List<GeoCode> findAll() {
        List<GeoCode> geoCodeList = new ArrayList<>();
        Set<String> keys = redisTemplate.keys(KEY_PAT);

        if (!Objects.requireNonNullElse(keys, Collections.emptyList()).isEmpty()) {
            for (String key : keys) {
                GeoCode geoCode = (GeoCode) redisTemplate.opsForValue().get(key);
                if (geoCode != null) {
                    geoCodeList.add(geoCode);
                }
            }
        }

        return geoCodeList;
    }
}