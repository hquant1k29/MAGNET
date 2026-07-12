public class GPTCloneBench  {

public static void main (String [] args)  {
	
    String s1 = "Cat";
		
    String s2 = "Cat";
		
    String s3 = new String ("Dog");
		
    if (s1 == s2)  {
		
        System.out.println ("true");
			
    
		} else  {
		
        System.out.println ("false");
			
    
		}
    if (s1 == s3)  {
		
        System.out.println ("true");
			
    
		} else  {
		
        System.out.println ("false");
			
    
		}
    if (s1.equals (s3))  {
		
        System.out.println ("true");
			
    
		} else  {
		
        System.out.println ("False");
			
    
		}

	}


}