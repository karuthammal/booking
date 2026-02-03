package inheritance;
class Parent{
	void eat() {
		System.out.println("This is eat");
	}
}
class Child extends Parent{
	void examfees() {
		System.out.println("This is examfees");
	}
}
public class Mainclass {

	public static void main(String[] args) {
		Child l = new Child();
		l.eat();
		l.examfees();
	}

}
