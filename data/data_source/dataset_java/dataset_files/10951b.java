public class GPTCloneBench  {

 public static void main(String[] args)  {
	
    String needle = "ABC";
		
    String haystack = "ABCDSGDABCSAGAABCCCCAAABAABC";
		
    int numberOfOccurrences = 0;
		
    while(haystack.contains(needle))  {
		
        haystack = haystack.replaceFirst(needle, "");
			
        numberOfOccurrences++;
			
    
		}
    System.out.println(numberOfOccurrences);
		

	}

}