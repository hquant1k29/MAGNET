public class GPTCloneBench  {

 public void filter (String [] words, String text)  {
	
    for (String word : words)  {
		
        if (text.toLowerCase ().matches("(.*)"+word.toLowerCase()+"(.*)"))  {
			
           System.out.println (text);
				
           break;
				
        
			}
    
		} 

	}


}