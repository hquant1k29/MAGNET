public class GPTCloneBench  {

  public static void main (String [] args)  {
	
    int count = 0;
		
    String str = "hi this is is is line";
		
    String [] tokens = str.split(" ");
		
    for (int i=0;
		 i<tokens.length;
		 i++) 
     {
		
        if (tokens[i].equals("is"))
         {
			
            count++;
				
        
			}
	
		}
    System.out.println (count);
		

	}


}