public class GPTCloneBench  {

public String nthShortWord(String[] words, int n)  {
	
    String result = "notFound";
		
    n = n < 0 ? 0 : n;
		
    for (String word : words)  {
		
        if (word.length() <= 3 && --n < 0)  {
			
            result = word;
				
            break;
				
        
			}
    
		}
    return result;
		

	}


}