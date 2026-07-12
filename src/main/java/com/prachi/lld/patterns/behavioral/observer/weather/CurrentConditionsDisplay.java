package com.prachi.lld.patterns.behavioral.observer.weather;

public class CurrentConditionsDisplay implements WeatherObserver{
    private final WeatherObservable weatherObservable;

    public CurrentConditionsDisplay(WeatherObservable weatherObservable){
        this.weatherObservable = weatherObservable;
        weatherObservable.addObserver(this);
    }
    @Override
    public void update() {
        System.out.println("Weather updated");
        display();
    }

    public void display(){
        System.out.println(weatherObservable.toString());
    }
}
