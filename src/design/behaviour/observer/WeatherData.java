package design.behaviour.observer;

import java.util.ArrayList;
import java.util.List;

public class WeatherData implements Subject{

	List<Observer> observers = new ArrayList<Observer>();
	int temperature;
	int humidity;
	int pressure;
	
	
	
	public void setWeatherData(int temperature, int humidity, int pressure) {
		this.temperature = temperature;
		this.humidity = humidity;
		this.pressure = pressure;
		changeWeatherData(temperature, humidity, pressure);
	}

	public WeatherData() {
		// TODO Auto-generated constructor stub
	}

	@Override
	public void addObserver(Observer o) {
		observers.add(o);
	}

	@Override
	public void removeObserver(Observer o) {
		//observers.		
	}

	@Override
	public void notifyObserver(Observer o) {
		o.update(temperature, humidity, pressure);
		
	}
	
	public void changeWeatherData(int temperature,int humidity, int pressure){
		this.temperature = temperature;
		this.humidity = humidity;
		this.pressure = pressure;
		for(int i=0;i<observers.size();i++){
			notifyObserver(observers.get(i));
		}
		
				
	}

}
