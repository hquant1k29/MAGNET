public class GPTCloneBench  {

public void filter (String [] words, String text)  {
	
    for (String word : words)  {
		
        if (text.contains(word) && text.equalsIgnoreCase(word))  {
			
            System.out.println(text);
				
            break;
				
        
			}
    
		}

	}


}