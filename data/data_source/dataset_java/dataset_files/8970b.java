public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    String word = "a b c";
		
    int spaceCount = 0;
		
    for (int i = 0;
		 i < word.length ();
		 i++)  {
		
        if (word.charAt (i) == ' ')  {
			
           spaceCount++;
				
        
			}
    
		}
    System.out.println ("Spaces in string: " + spaceCount);
		

	}


}