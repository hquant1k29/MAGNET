public class GPTCloneBench  {

  public void filter (String [] words, String text)  {
	
    String[] testWords = text.split("\\s+");
		
    boolean flag = true;
		
    for (String word : words)  {
		
        for (String tWord : testWords)  {
			
            flag = true;
				
            if (tWord.toLowerCase().contains(word.toLowerCase()))  {
				
                flag = false;
					
                break;
					
            
				} 
        
			}
    
		}
    
    if (flag)  {
		
        System.out.println(text);
			
    
		}

	}


}