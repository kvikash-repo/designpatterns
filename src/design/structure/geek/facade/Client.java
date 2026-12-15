package design.structure.geek.facade;

public class Client {
	public static void main(String[] args) {
		
		//Without facade, there is two sub systems to get veg and non-veg menu
		// one is VegResturant and other one is Non_vegMenu.
		VegResturant vr = new VegResturant();
		VegMenu vm = (VegMenu) vr.getMenu();
		
		Non_vegMenuResturant nvr = new Non_vegMenuResturant();
		Non_vegMenu nvm = (Non_vegMenu) nvr.getMenu();
		
		//With facade, there is common interface where all the subsystem implementation is there
		// and given to the client.
		HotelKeeperFacade hk = new HotelKeeperFacade();
		
		VegMenu vmenu = hk.getVegMenu();
		Non_vegMenu nvmenu = hk.getNon_vegMenu();
		
	}
}
