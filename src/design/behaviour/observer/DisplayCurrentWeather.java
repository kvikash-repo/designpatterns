package design.behaviour.observer;

public class DisplayCurrentWeather implements Observer{
	private Subject weatherData;
	
	public DisplayCurrentWeather(Subject weatherData) {
		this.weatherData = weatherData;
		weatherData.addObserver(this);
	}
	
	@Override
	public void update(int temperature, int humidity, int pressure) {
		System.out.println("Current weather displayed. "+temperature+" "+humidity+" "+pressure);
	}

}
