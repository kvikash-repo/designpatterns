package design.structure.geek.facade;

public class VegResturant implements Hotel {

	@Override
	public Menus getMenu() {
		VegMenu v =  new VegMenu();
		System.out.println("Veg Menu");
		return v;
	}

}
