public class GPTCloneBench  {

  public void filter (String [] words, String text)  {
	
    boolean found = false;
		
    for (String word : words)  {
		
        if (text.toLowerCase().contains(word.toLowerCase()))  {
			
            found = true;
				
            break;
				
        
			} 
    
		}
    
    if (!found)  {
		
        System.out.println(text);
			
    
		}

	}


}