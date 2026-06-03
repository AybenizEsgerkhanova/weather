package com.aybeniz.weather.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
public class WeatherResponse {
    private CityDto city;
    private CurrentWeatherDto current_weather;
    private List<DailyWeatherDto> daily_weather;
    private List<HourlyWeatherDto> hourly_weather;
}
