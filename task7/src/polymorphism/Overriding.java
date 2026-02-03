package polymorphism;

public class Overriding {
	public void output(String name) {
		System.out.println("name :"+name);
	}

	public static void main(String[] args) {
		Overriding p = new Overriding();
		p.output("karuthammal");
	}

}
