package design.structure.geek.facade;

public class Non_vegMenuResturant implements Hotel {

	@Override
	public Menus getMenu() {
		Non_vegMenu nv = new Non_vegMenu();
		System.out.println("Non_veg Menu");
		return nv;
	}

}
