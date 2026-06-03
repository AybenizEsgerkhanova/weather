package com.aybeniz.weather.repository;

import com.aybeniz.weather.entity.DailyWeather;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DailyWeatherRepository extends JpaRepository<DailyWeather,Integer> {
    List<DailyWeather> findByCityIdOrderByForecastDateAsc(Integer city_id);
}
