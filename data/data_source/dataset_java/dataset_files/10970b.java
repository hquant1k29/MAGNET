public class GPTCloneBench  {

  public void filter (String [] words, String text)  {
	
    boolean found = true;
		
    for (String word : words)  {
		
        if (!text.toLowerCase().contains(word.toLowerCase()))  {
			
            found = false;
				
            break;
				
        
			} 
    
		}
    
    if (found)  {
		
        System.out.println(text);
			
    
		}

	}


}