package charan;

public class Doubt {


	public static void main(String[] args) {

		StringBuffer s=new StringBuffer( "Charan");
		
		//System.out.println(s);
		s.append(" devarakonda");
		System.out.println(s);
		
		s.append(" sri", 0, 4);
		System.out.println(s);
		
		int i=s.indexOf("sri");
		System.out.println(i);
		
	}
}