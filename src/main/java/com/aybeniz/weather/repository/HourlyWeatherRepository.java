package com.aybeniz.weather.repository;

import com.aybeniz.weather.entity.HourlyWeather;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface HourlyWeatherRepository extends JpaRepository<HourlyWeather,Integer> {
    List<HourlyWeather> findByCityIdOrderByRecordedAtAsc(Integer city_id);
}
