package design.structure.geek.facade;

public class HotelKeeperFacade {
	public VegMenu getVegMenu(){
		VegResturant vr = new VegResturant();
		return (VegMenu)vr.getMenu();
	}
	
	public Non_vegMenu getNon_vegMenu(){
		Non_vegMenuResturant nvr = new Non_vegMenuResturant();
		return (Non_vegMenu)nvr.getMenu();
	}
	
	public BothVeg_NonVegMenu getBothVeg_NonVegMenu(){
		BothVeg_NonVegResturant bnvr = new BothVeg_NonVegResturant();
		return (BothVeg_NonVegMenu)bnvr.getMenu();
	}
}
