package inheritance;
class Human{
	void eat() {
		System.out.println("This is eat");
	}
}
class children extends Human{
	void smile() {
		System.out.println("This is smile");
	}
}
class Grandchild extends children{
	void cry() {
		System.out.println("This is cry ");
	}
}

public class Multilevel {

	public static void main(String[] args) {
		Grandchild k = new Grandchild();
		k.cry();
		k.eat();
		k.smile();
	}

}
