public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    String s1 = "Bullet";
		
    String s2 = "Bullet";
		
    String s3 = new String ("Bullet");
		    System.out.println(s1 == s2);
		
    System.out.println(s1 == s3);
		
    System.out.println(s1.equals(s3));
		

	}


}