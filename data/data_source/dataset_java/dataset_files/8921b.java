public class GPTCloneBench  {

 public String nthShortWord(String[] words, int n)  {
	
     int nthShortWord = 0;
		
     String shortWord = "notFound";
		
     int i = 0;
		
     while (i < words.length)  {
		
         if (words[i].length() <= 3 && nthShortWord == n - 1)  {
			
             shortWord = words[i];
				
             break;
				
         
			}
         nthShortWord++;
			
         i++;
			
     
		}
     return shortWord;
		

	}


}