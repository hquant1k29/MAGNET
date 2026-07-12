public class GPTCloneBench  {

  public void filter (String [] words, String text)  {
	
    String[] testWords = text.split("\\s+");
		
    boolean allWordsFound = true;
		
    for (String word : words)  {
		
        boolean found = false;
			
        for (String tWord : testWords)  {
			
            if (tWord.toLowerCase().contains(word.toLowerCase()))  {
				
                found = true;
					
                break;
					
            
				} 
        
			}
        if (!found)  {
			
            allWordsFound = false;
				
            break;
				
        
			}
    
		}
    
    if (allWordsFound)  {
		
        System.out.println(text);
			
    
		}

	}


}