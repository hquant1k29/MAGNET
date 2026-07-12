public class GPTCloneBench  {

 public static void main(String[] args)  {
	
    String needle = "ABC";
		
    String haystack = "ABCDSGDABCSAGAABCCCCAAABAABC";
		
    int numberOfOccurrences = 0;
		
    for(int i=0;
		 i<haystack.length();
		 i++)  {
		
        if(haystack.charAt(i) == needle.charAt(0))  {
			
            if(haystack.substring(i).startsWith(needle)) {
				
                numberOfOccurrences++;
					
            
				}
        
			}
    
		}
    System.out.println(numberOfOccurrences);
		

	}

}