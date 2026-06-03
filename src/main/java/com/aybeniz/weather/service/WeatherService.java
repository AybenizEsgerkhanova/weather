package com.aybeniz.weather.service;

import com.aybeniz.weather.dto.*;
import com.aybeniz.weather.entity.City;
import com.aybeniz.weather.entity.CurrentWeather;
import com.aybeniz.weather.repository.CityRepository;
import com.aybeniz.weather.repository.CurrentWeatherRepository;
import com.aybeniz.weather.repository.DailyWeatherRepository;
import com.aybeniz.weather.repository.HourlyWeatherRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class WeatherService {

    private final CityRepository cityRepository;
    private final CurrentWeatherRepository currentWeatherRepository;
    private final DailyWeatherRepository dailyWeatherRepository;
    private final HourlyWeatherRepository hourlyWeatherRepository;

    public WeatherResponse getWeatherByCity(String cityName) {

        City city = cityRepository.findByNameIgnoreCase(cityName)
                .orElse(null);

        if (city == null) {
            return null;
        }

        CurrentWeather currentWeather = (CurrentWeather) currentWeatherRepository
                .findTopByCityIdOrderByRecordedAtDesc(city.getId())
                .orElse(null);

        CurrentWeatherDto currentDto = null;

        if (currentWeather != null) {
            currentDto = new CurrentWeatherDto(
                    currentWeather.getTemperature(),
                    currentWeather.getWindSpeed(),
                    currentWeather.getWindDirection(),
                    currentWeather.getPressure(),
                    currentWeather.getHumidity(),
                    currentWeather.getUvIndex(),
                    currentWeather.getVisibilityKm(),
                    currentWeather.getVisibilityCondition(),
                    currentWeather.getDewPoint(),
                    currentWeather.getSunsetTime(),
                    currentWeather.getSunriseTime(),
                    currentWeather.getWeatherDescription(),
                    currentWeather.getWeatherIcon(),
                    currentWeather.getRecordedAt()
            );
        }

        List<DailyWeatherDto> weeklyForecast = dailyWeatherRepository
                .findByCityIdOrderByForecastDateAsc(city.getId())
                .stream()
                .map(dailyWeather -> new DailyWeatherDto(
                        dailyWeather.getForecastDate().atStartOfDay(),
                        dailyWeather.getDayName(),
                        dailyWeather.getTemperature(),
                        dailyWeather.getWeatherDescription(),
                        dailyWeather.getWeatherIcon()
                ))
                .toList();

        List<HourlyWeatherDto> hourly = hourlyWeatherRepository
                .findByCityIdOrderByRecordedAtAsc(city.getId())
                .stream()
                .map(hourlyWeather -> new HourlyWeatherDto(
                        hourlyWeather.getHourLabel(),
                        hourlyWeather.getWindSpeed(),
                        hourlyWeather.getRainProbability(),
                        hourlyWeather.getRainCondition()
                ))
                .toList();

        return new WeatherResponse(
                new CityDto(
                        city.getName(),
                        city.getCountryCode(),
                        city.getCountryName()
                ),
                currentDto,
                weeklyForecast,
                hourly
        );
    }
}