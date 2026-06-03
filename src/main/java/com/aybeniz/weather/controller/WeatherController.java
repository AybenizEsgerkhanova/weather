package com.aybeniz.weather.controller;

import com.aybeniz.weather.dto.ApiResponse;
import com.aybeniz.weather.dto.WeatherResponse;
import com.aybeniz.weather.service.WeatherService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/weather")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:3000")
public class WeatherController {

    private final WeatherService weatherService;

    @GetMapping
    public ResponseEntity<ApiResponse<WeatherResponse>> getWeather(
            @RequestParam(required = false) String city
    ) {
        if (city == null || city.trim().isEmpty()) {
            return ResponseEntity
                    .badRequest()
                    .body(new ApiResponse<>(
                            false,
                            "city parametri göndərilməyib",
                            null
                    ));
        }

        WeatherResponse weatherResponse = weatherService.getWeatherByCity(city);

        if (weatherResponse == null) {
            return ResponseEntity
                    .status(404)
                    .body(new ApiResponse<>(
                            false,
                            "Şəhər tapılmadı",
                            null
                    ));
        }

        return ResponseEntity
                .ok(new ApiResponse<>(
                        true,
                        "OK",
                        weatherResponse
                ));
    }
}