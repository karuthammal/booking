package constructor;

public class Copy {
	String a;
	int b;
	Copy(String a,int b){
		System.out.println("This is copied constructor");
	}

	public static void main(String[] args) {
		Copy p = new Copy("Null",0);

	}

}
