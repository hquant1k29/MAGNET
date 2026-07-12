public class GPTCloneBench  {

 public static void main(String[] args)  {
	
    String needle = "ABC";
		
    String haystack = "ABCDSGDABCSAGAABCCCCAAABAABC";
		
    int numberOfOccurrences = 0;
		
    int index = haystack.indexOf(needle);
		
    while (index > -1)  {
		
        numberOfOccurrences++;
			
        haystack = haystack.substring(index + 1);
			
        index = haystack.indexOf(needle);
			
    
		}
    System.out.println(numberOfOccurrences);
		

	}


}