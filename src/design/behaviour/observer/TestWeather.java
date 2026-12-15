package design.behaviour.observer;

public class TestWeather {
	public static void main(String[] args) {
		WeatherData weatherData = new WeatherData();
		Observer ob = new DisplayCurrentWeather(weatherData);
		ob = new DisplayStatisticsWeather(weatherData);
		ob = new DisplayFutureWeather(weatherData);
		
		weatherData.setWeatherData(1, 2, 3);
		weatherData.setWeatherData(2, 2, 3);
		weatherData.setWeatherData(3, 2, 3);
		

	}
}
