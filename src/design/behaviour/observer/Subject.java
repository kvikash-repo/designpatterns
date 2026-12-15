package design.behaviour.observer;

public interface Subject {
	void addObserver(Observer o);
	void removeObserver(Observer o);
	void notifyObserver(Observer o);
}
