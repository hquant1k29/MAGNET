public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    String s1 = "Cat";
		
    String s2 = new String("Cat");
		
    String s3 = s2;
		
    if (s1.equals (s2))  {
		
        System.out.println ("true");
			
    
		} else  {
		
        System.out.println ("false");
			
    
		}
    if (s1 == s3)  {
		
        System.out.println ("true");
			
    
		} else  {
		
        System.out.println ("false");
			
    
		}
    if (s1.compareTo(s3) == 0)  {
		
        System.out.println ("true");
			
    
		} else  {
		
        System.out.println ("False");
			
    
		}

	}


}