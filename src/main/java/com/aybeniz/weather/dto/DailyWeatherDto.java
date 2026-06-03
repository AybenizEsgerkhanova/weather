package com.aybeniz.weather.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
public class DailyWeatherDto {
    private LocalDateTime forecast_date;
    private String dayName;
    private BigDecimal temperature;
    private String weatherDescription;
    private String weatherIcon;


}
