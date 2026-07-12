public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    int spaceCount = 0;
		
    for (int i = 0;
		 i < args[0].length ();
		 i++)  {
		
        if (args[0].substring(i, i + 1).equals(" "))  {
			
            spaceCount ++;
				
        
			}
    
		}
    System.out.println ("Spaces in string: " + spaceCount);
		

	}


}