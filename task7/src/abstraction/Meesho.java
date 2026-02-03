package abstraction;

abstract class Meesho {
	abstract void draw();
	{
		System.out.println("This is draw");
	}
	static class flipkart extends Meesho{
		void draw() {
			System.out.println("This is flipkart");
		}
	}
	static class amazon extends Meesho{
		void draw() {
			System.out.println("This is amazon");
		}
	}

	public static void main(String[] args) {
		Meesho l = new flipkart();
		l.draw();
		Meesho j = new amazon();
		j.draw();

	}

}
