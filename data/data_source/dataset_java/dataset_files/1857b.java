public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    int count = 0;
		
    String str = "hi this is is is line";
		
    String [] words = str.split(" ");
		
    for (int i=0;
		 i<words.length;
		 i++) 
     {
		
        if (words[i].matches("(?i:is)"))
         {
			
            count++;
				
        
			}
	
		}
    System.out.println (count );
		

	}


}