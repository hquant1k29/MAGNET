public class GPTCloneBench  {

public String nthShortWord(String[] words, int n)  {
	
    int count = 0;
		
    for(String word : words)  {
		
        if(word.length() <= 3 && ++count == n) return word;
			
    
		}
    return "notFound";
		

	}


}