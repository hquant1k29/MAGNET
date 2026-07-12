public class GPTCloneBench  {

 public static void main(String[] args)  {
	
    String needle = "ABC";
		
    String haystack = "ABCDSGDABCSAGAABCCCCAAABAABC";
		
    int numberOfOccurrences = 0;
		
    int index = 0;
		
    while (index <= haystack.length() - needle.length())  {
		
        if(haystack.regionMatches(index, needle, 0, needle.length()))  {
			
            numberOfOccurrences++;
				
        
			}
        index++;
			
    
		}
    System.out.println(numberOfOccurrences);
		

	}

}