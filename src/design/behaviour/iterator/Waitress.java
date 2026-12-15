package design.behaviour.iterator;

import java.util.ArrayList;

public class Waitress {
	PancakeHouseMenu pancakeHouseMenu;
	DinerMenu dinerMenu;
	 
	 public Waitress(PancakeHouseMenu pancakeHouseMenu, DinerMenu dinerMenu) {
		 this.pancakeHouseMenu = pancakeHouseMenu;
		 this.dinerMenu = dinerMenu;
	 }
	 
	 public void printMenu() {
		 PancakeHouseMenu pancakeHouseMenu = new PancakeHouseMenu();
		 ArrayList breakfastItems = pancakeHouseMenu.getMenuItems();
		 DinerMenu dinerMenu = new DinerMenu();
		 MenuItem[] lunchItems = dinerMenu.getMenuItems();
		 
		 for (int i = 0; i < breakfastItems.size(); i++) {
			 MenuItem menuItem = (MenuItem)breakfastItems.get(i);
			 System.out.print(menuItem.getName() + " ");
			 System.out.println(menuItem.getPrice() +" ");
			 System.out.println(menuItem.getDescription());
			}
		 
		for (int i = 0; i < lunchItems.length; i++) {
			 MenuItem menuItem = lunchItems[i];
			 System.out.print(menuItem.getName() + " ");
			 System.out.println(menuItem.getPrice() + " ");
			 System.out.println(menuItem.getDescription());
		}
		 
	 }
	
	/* public void printMenu() {
		 Iterator pancakeIterator = pancakeHouseMenu.createIterator();
		 Iterator dinerIterator = dinerMenu.createIterator();
		 System.out.println("MENU\n----\nBREAKFAST");
		 printMenu(pancakeIterator);
		 System.out.println("\nLUNCH");
		 printMenu(dinerIterator);
	 }
	
	 private void printMenu(Iterator iterator) {
		 while (iterator.hasNext()) {
		 MenuItem menuItem = (MenuItem)iterator.next();
		 System.out.print(menuItem.getName() + ", ");
		 System.out.print(menuItem.getPrice() + " -- ");
		 System.out.println(menuItem.getDescription());
		 }
	 }*/
	 // other methods here
}
