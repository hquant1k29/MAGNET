public class GPTCloneBench  {

 public String nthShortWord(String[] words, int n)  {
	
    int nthShortWord = 0;
		
    String shortWord = "notFound";
		
    for (int i = n-1;
		 i < words.length;
		 i++)  {
		
        if (words[i].length() <= 3)  {
			
            shortWord = words[i];
				
            break;
				
        
			}
    
		}
    return shortWord;
		

	}


}