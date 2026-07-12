public class GPTCloneBench  {

public void filter (String [] words, String text)  {
	
    for (int idx = 0;
		 idx < words.length;
		 idx++)  {
		
        if (text.toLowerCase ().contains (words[idx].toLowerCase ()))  {
			
            System.out.println (text);
				
            break;
				
        
			}
    
		}

	}


}