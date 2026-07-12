public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    String s1 = "Company";
		
    String s2 = "Company";
		
    String s3 = new String ("Company");
		    System.out.println(s1 == s2);
		
    System.out.println(s1 == s3);
		
    System.out.println(s1.equals(s3));
		

	}


}