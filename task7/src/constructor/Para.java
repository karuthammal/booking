package constructor;

public class Para {
	int a;
	int b;
	Para(int a,int b){
		System.out.println(a*b);
	}

	public static void main(String[] args) {
		Para h = new Para(2,3);
	}

}
