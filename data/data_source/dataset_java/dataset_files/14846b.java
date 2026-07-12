public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    String s1 = "Tom";
		
    String s2 = "Jerry";
		
    String s3 = new String ("Tom");
		    System.out.println(s1 == s2);
		
    System.out.println(s1 == s3);
		
    System.out.println(s1.equals(s3));
		

	}


}