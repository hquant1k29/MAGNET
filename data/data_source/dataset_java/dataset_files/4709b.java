public class GPTCloneBench  {

 public void filter (String [] words, String text)  {
	
    for (int i = words.length-1 ;
		
    i > 0;
		 i --)  {
		
        if (text.toLowerCase ().contains (words [i].toLowerCase ()))  {
			
            System.out.println (text);
				
            break;
				
        
			}
    
		}

	}


}