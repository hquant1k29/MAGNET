public class GPTCloneBench  {

public static void main (String [] args)  {
	
    String word = "a b c";
		
    int spaceCount = 0;
		
    int i = -1;
		
    while ((i = word.indexOf(" ", i + 1)) != -1)  {
		
        spaceCount++;
			
    
		}
    System.out.println ("Spaces in string: " + spaceCount);
		

	}


}