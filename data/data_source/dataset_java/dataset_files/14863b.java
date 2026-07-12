public class GPTCloneBench  {

 public static void main(String[] args)  {
	
    String needle = "ABC";
		
    String haystack = "ABCDSGDABCSAGAABCCCCAAABAABC";
		
    int numberOfOccurrences = 0;
		
    for (int index=0;
		 index<haystack.length() - needle.length() + 1;
		 index++)  {
		
        if (haystack.substring(index, index + needle.length()).equals(needle))  {
			
            numberOfOccurrences++;
				
        
			}
    
		}
    System.out.println(numberOfOccurrences);
		

	}

}