public class GPTCloneBench  {

public String nthShortWord (String [] words, int n)  {
	
    int nthShortWord = 0;
		
    String shortWord = "notFound";
		
    int lenWords = words.length;
		
    for (int i = 0;
		 i < lenWords;
		 i++)  {
		
        int lengthCurrWord = words[i].length();
			
        if (lengthCurrWord <= 3)  {
			
            nthShortWord ++;
				
            if (nthShortWord == n)  {
				
                shortWord = words[i];
					
                break;
					
            
				}
        
			}
    
		}
    return shortWord;
		

	}


}