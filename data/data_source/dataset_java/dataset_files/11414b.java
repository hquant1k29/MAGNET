public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    String s1 = "1010";
		
    String s2 = "1010";
		
    String s3 = new String ("1010");
		    System.out.println(s1 == s2);
		
    System.out.println(s1 == s3);
		
    System.out.println(s1.equals(s3));
		

	}


}