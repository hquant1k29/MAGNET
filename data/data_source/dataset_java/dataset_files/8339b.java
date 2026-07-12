public class GPTCloneBench  {

 public void filter (String [] words, String text)  {
	
    for (String word : words)  {
		
        if (text.toLowerCase ().contains (word.toLowerCase ()))  {
			
            System.out.println (text);
				
            break;
				
        
			}
    
		}

	}


}