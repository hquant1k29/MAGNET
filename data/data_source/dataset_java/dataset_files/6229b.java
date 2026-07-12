public class GPTCloneBench  {

 public String nthShortWord (String [] words, int n)  {
	
   int nthShortWord = 0;
		
   String shortWord = "notFound";
		
   for (String word :words)  {
		
       if (word.length() <= 3)  {
			
           nthShortWord++;
				
           if (nthShortWord == n)  {
				
               shortWord = word;
					
               break;
					
           
				}
       
			}
   
		}
   return shortWord;
		

	}


}