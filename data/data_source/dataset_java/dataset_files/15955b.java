public class GPTCloneBench  {

public void filter(String[] words, String text)  {
	
    boolean contains = false;
		
    for(String word: words)  {
		
        if(text.toLowerCase().contains(word.toLowerCase()))  {
			
            contains = true;
				
        
			}
    
		}
    if(contains)  {
		
        System.out.println(text);
			
    
		}

	}


}