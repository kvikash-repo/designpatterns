package design.structure.geek.facade;

public class BothVeg_NonVegResturant implements Hotel {

	@Override
	public Menus getMenu() {
		BothVeg_NonVegMenu bnv = new BothVeg_NonVegMenu();
		return bnv;
	}

}
