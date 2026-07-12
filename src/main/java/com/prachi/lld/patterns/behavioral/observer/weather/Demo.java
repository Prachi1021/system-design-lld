package com.prachi.lld.patterns.behavioral.observer.weather;

public class Demo {

    public static void main(String[] args) {
        WeatherObservable weatherStation = new WeatherStation();

        CurrentConditionsDisplay currentConditionsDisplay = new CurrentConditionsDisplay(weatherStation);
        ForecastDisplay forecastDisplay = new ForecastDisplay(weatherStation);

        // Simulate weather data updates
        weatherStation.setWeatherReadings(25.0f, 65.0f, 1013.0f);
        weatherStation.setWeatherReadings(30.0f, 70.0f, 1010.0f);

        weatherStation.removeObserver(currentConditionsDisplay);

        weatherStation.setWeatherReadings(28.0f, 60.0f, 1008.0f);

    }
}
