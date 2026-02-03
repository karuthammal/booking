package statement;

public class Nested {

	public static void main(String[] args) {
		int a = 20;int b = 30;int c = 50;
		if(a<b) {
			System.out.println("b is greater");
		}
		if(b<c){
			System.out.println("c is greater");
		}
		else
		{
			System.out.println("a is greater");
		}

	}

}
