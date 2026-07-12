public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    String s1 = "Hotel";
		
    String s2 = "Cafe";
		
    String s3 = new String ("Hotel");
		    System.out.println(s1 == s2);
		
    System.out.println(s1 == s3);
		
    System.out.println(s1.equals(s3));
		

	}


}