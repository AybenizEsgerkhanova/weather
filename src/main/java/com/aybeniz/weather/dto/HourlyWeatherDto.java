package com.aybeniz.weather.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
public class HourlyWeatherDto {
    private String hour_label;
    private BigDecimal wind_speed;
    private Integer rain_probability;
    private String rain_condition;
}
