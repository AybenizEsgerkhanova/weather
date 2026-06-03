package com.aybeniz.weather.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Getter
@Setter
@AllArgsConstructor
public class CurrentWeatherDto {
    private BigDecimal temperature;
    private BigDecimal windSpeed;
    private String windDirection;
    private Integer pressure;
    private  Integer humidity;
    private BigDecimal uvIndex;
    private BigDecimal visibilityKm;
    private String visibilityCondition;
    private BigDecimal dewPoint;
    private LocalDateTime sunriseTime;
    private LocalDateTime sunsetTime;
    private String weatherDescription;
    private String weatherIcon;
    private LocalDateTime recordedAt;


}
