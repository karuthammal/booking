package inheritance;
class animal{
	void eat() {
		System.out.println("This is eat");
	}
}
class Cat extends animal{
	void meow() {
		System.out.println("This is meow");
	}
}
class Dog extends animal{
	void bark() {
		System.out.println("This is bark");
	}
}

public class Hierarchial {

	public static void main(String[] args) {
		Cat j = new Cat();
		j.eat();
		j.meow();
		Dog  l = new Dog();
		l.bark();
		l.eat();
	}

}
