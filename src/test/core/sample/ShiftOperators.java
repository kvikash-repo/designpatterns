package test.core.sample;

public class ShiftOperators {
	public static void main(String[] args) {
			//System.out.println(32<<1);
		int age = 24;
        assert age <= 18 : "Can not vote";
        System.out.println("The voter's age is " + age);
	}
}
