package design.structure.geek.facade;

public class CustomerClient {
	public static void main(String[] args) {
		HotelKeeperFacade hkp =  new HotelKeeperFacade();
		VegMenu vm = hkp.getVegMenu();
		Non_vegMenu nvm = hkp.getNon_vegMenu();
		BothVeg_NonVegMenu bvnvm = hkp.getBothVeg_NonVegMenu();
	}
}
