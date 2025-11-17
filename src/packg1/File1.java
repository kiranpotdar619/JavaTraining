package packg1;

public class File1 {

	static int a = 4;
	String s = "java";
	float b = 42.5f;
	
	
	public void method1() {
		int i = 4;
		String s2 = "ABCD";
		
		System.out.println("i: "+i+"\ns2: "+s2);
		
	}
	public static void main(String[] args) {
		
		File1 f1 = new File1();
		System.out.println(a);
		System.out.println(f1.s);
		System.out.println(f1.b);
		
		f1.method1();
		
	}

}
