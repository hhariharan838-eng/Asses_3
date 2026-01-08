package Asses_3;

public class l_i_s {
	int a=10;//instance
	static int b=20;//static
	void disp() {
		int c=20;//local
		System.out.println(a+b+c);
	}
	public static void main(String[] args) {
		l_i_s sc=new l_i_s();
		sc.disp();	
	}
	
}
	