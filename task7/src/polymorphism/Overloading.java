package polymorphism;

public class Overloading {
	public void shs(String address) {
		System.out.println("address :"+address);
	}
	public void shs(int marks) {
		System.out.println("marks :"+marks);
		
	}

	public static void main(String[] args) {
		Overloading r = new Overloading();
		r.shs(90);
		r.shs("kovil street");
	}

}
