public class GPTCloneBench  {

 public String nthShortWord (String [] words, int n)  {
	
    int nthShortWord = 0;
		
    String shortWord = "notFound";
		
    int i = 0;
		
    while (i < words.length && nthShortWord < n)  {
		
        if (words[i].length() <= 3)  {
			
            nthShortWord++;
				
            if (nthShortWord == n)  {
				
                shortWord = words[i];
					
                break;
					
            
				}
        
			}
        i++;
			
    
		}
    return shortWord;
		

	}


}