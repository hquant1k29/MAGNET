public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    int spaceCount = 0;
		
    for (char c : args[0].toCharArray())  {
		
        if (c == ' ')
            spaceCount++;
			
    
		}
    System.out.println ("Spaces in string: " + spaceCount);
		

	}


}