public class GPTCloneBench  {

  public void filter (String [] words, String text)  {
	
    boolean match = true;
		
    for (int i = 0;
		
    i < words.length;
		 i ++)  {
		
        if (!text.toLowerCase().contains(words[i].toLowerCase()))  {
			
            match = false;
				
            break;
				
        
			} 
    
		}
    
    if (!match)  {
		
        System.out.println(text);
			
    
		}

	}


}