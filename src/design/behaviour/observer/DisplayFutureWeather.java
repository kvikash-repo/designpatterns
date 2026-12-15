package design.behaviour.observer;

public class DisplayFutureWeather implements Observer {
	private Subject weatherdata;
	
	public  DisplayFutureWeather(Subject weatherdata) {
		this.weatherdata = weatherdata;
		weatherdata.addObserver(this);
	}

	@Override
	public void update(int temperature, int humidity, int pressure) {
		System.out.println("Future weather displayed.  "+temperature+" "+humidity+" "+pressure);
	}

}
