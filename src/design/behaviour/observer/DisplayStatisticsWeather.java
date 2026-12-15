package design.behaviour.observer;

public class DisplayStatisticsWeather implements Observer {
	private Subject weatherdata;
	
	public  DisplayStatisticsWeather(Subject weatherdata) {
		this.weatherdata = weatherdata;
		weatherdata.addObserver(this);
	}
	@Override
	public void update(int temperature, int humidity, int pressure) {
		System.out.println("Weather statistics displayed. "+temperature+" "+humidity+" "+pressure);
	}

}
