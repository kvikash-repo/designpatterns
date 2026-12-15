package design.structure.geek.adaptor;

public class Sparrow implements Bird {

	@Override
	public void fly() {
		System.out.println("Sparrow can fly");
	}

	@Override
	public void makeSound() {
		System.out.println("Sparrow can make sound..chirp..chirp");
	}

}
