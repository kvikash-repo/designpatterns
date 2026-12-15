package test.core.interfaceMethods;

public class IFImpl {

	public static void main(String[] args) {
		InterfaceFunctional inf = ()->System.out.println("aaa");
		inf.show();
		inf.display();
		InterfaceFunctional.display1();
	}
	
}
