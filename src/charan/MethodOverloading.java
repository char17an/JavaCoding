package charan;

public class MethodOverloading {

	void area(int a) {
		int area=a*a;
		System.out.println("Area of square is:"+area);
	}
	
	void area(int a,int b) {
		int area = a*b;
		System.out.println("Area of Reactangle is:"+area);
	}
	
	void area(float r) {
		float area=(float) (r*r*3.14);
		System.out.println("Area of circle is:"+area);
		
	}
	public static void main(String[] args) {
		
		MethodOverloading obj = new MethodOverloading();
		obj.area(4);
		obj.area(5, 10);
		obj.area(5.5f);
	}
	
}
