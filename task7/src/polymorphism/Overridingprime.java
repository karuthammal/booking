package polymorphism;

public class Overridingprime {
	public void output(int age) {
		System.out.println("age :"+age);
	}

	public static void main(String[] args) {
		Overridingprime h = new Overridingprime();
		h.output(20);
		
		Overriding p = new Overriding();
		p.output("karuthammal");
		
	}

}
