public class GPTCloneBench  {

public static void main (String [] args)  {
	
    String s1 = "Car";
		
    String s2 = "Bike";
		
    String s3 = new String ("Car");
		    System.out.println(s1 == s2);
		
    System.out.println(s1 == s3);
		
    System.out.println(s1.equals(s3));
		

	}


}