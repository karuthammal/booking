package encpaulation;

public class Encaps {
	private String name;
	private int mark;
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name=name;
	}
	public int getMark() {
		return mark;
	}
	public void setMark(int mark) {
		this.mark=mark;
		
	}

	public static void main(String[] args) {
		Encaps h = new Encaps();
		h.setMark(20);
		h.setName("karuthammal");
		System.out.println("h.setName :"+h.getName());
		System.out.println("h.setMark :"+h.getMark());
	}

}
