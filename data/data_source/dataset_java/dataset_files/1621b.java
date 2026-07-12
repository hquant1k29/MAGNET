public class GPTCloneBench  {

public void filter(String[] words, String text)  {
	
    for (int i = 0;
		
    i < words.length;
		 i++)  {
		
        if (text.toUpperCase().contains(words[i].toUpperCase()))  {
			
            System.out.println(text);
				
            break;
				
        
			}
    
		}

	}


}