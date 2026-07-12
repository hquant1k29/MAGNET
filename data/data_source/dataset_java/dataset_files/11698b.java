public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    int spaceCount = 0;
		
    char[] chars = args[0].toCharArray();
		
    for(int i=0;
		i<chars.length;
		i++)
     {
		
        if(Character.isWhitespace(chars[i]))
         {
			
            spaceCount++;
				
        
			}
    
		}
    System.out.println ("Spaces in string: " + spaceCount);
		

	}


}