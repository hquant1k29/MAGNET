public class GPTCloneBench  {

  public void filter (String [] words, String text)  {
	
    boolean flag = true;
		
     
    for (String word : words)  {
		
        if (text.toLowerCase().contains(word.toLowerCase()))  {
			
            flag = false;
				
            break;
				
        
			} 
    
		}
    
    if (flag)  {
		
        System.out.println(text);
			
    
		}

	}


}