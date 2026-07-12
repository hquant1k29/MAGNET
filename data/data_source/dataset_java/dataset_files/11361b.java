public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    String word = args[0];
		
    int spaceCount = 0;
		
    for (int i = 0;
		 i < word.length ();
		 i++)  {
		
        if (Character.isWhitespace(word.charAt (i)))  {
			
           spaceCount++;
				
        
			}
    
		}
    System.out.println ("Spaces in string: " + spaceCount);
		

	}


}