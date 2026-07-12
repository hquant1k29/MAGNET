public class GPTCloneBench  {

public String nthShortWord (String [] words, int n)  {
	
    String shortWord = "notFound";
		
    int nthShortWord = 0;
		
    int i = 0;
		
    while (i < words.length)  {
		
        if (words [i].length () <= 3)  {
			
            nthShortWord ++;
				
            if (nthShortWord == n)  {
				
                shortWord = nthShortWord [i];
					
                break;
					
            
				}
        
			}
        i++;
			
    
		}
    return shortWord;
		

	}


}