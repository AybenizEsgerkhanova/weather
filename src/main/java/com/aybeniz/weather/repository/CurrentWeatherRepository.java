package com.aybeniz.weather.repository;

import com.aybeniz.weather.entity.CurrentWeather;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CurrentWeatherRepository extends JpaRepository<CurrentWeather,Integer> {
    Optional<CurrentWeather> findTopByCityIdOrderByRecordedAtDesc(Integer city_id);
}
