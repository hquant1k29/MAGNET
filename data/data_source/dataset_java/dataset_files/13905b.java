public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    String word = "a b c";
		
    int spaceCount = 0;
		
    for (String s : word.split("\\s+"))  {
		
        spaceCount++;
			
    
		}
    System.out.println ("Spaces in string: " + spaceCount);
		

	}


}