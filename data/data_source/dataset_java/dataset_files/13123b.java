public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    int spaceCount = 0;
		
    for (int i = 0;
		 i < args[0].length ();
		 i++)  {
		
        char c = args[0].charAt (i);
			
        if (Character.isWhitespace(c))  {
			
            spaceCount ++;
				
        
			}
    
		}
    System.out.println ("Spaces in string: " + spaceCount);
		

	}


}