public class GPTCloneBench  {

public void filter(String[] words, String text)  {
	
    String newText = text.toLowerCase();
		
    for (int i = 0;
		
    i < words.length;
		 i++)  {
		
        if (newText.contains(words[i].toLowerCase()))  {
			
            System.out.println(text);
				
            break;
				
        
			}
    
		}

	}


}