public class GPTCloneBench  {

 public static void main(String[] args)  {
	
    String needle = "ABC";
		
    String haystack = "ABCDSGDABCSAGAABCCCCAAABAABC";
		
    int numberOfOccurrences = 0;
		
    int index = haystack.indexOf(needle);
		
    while (index >= 0)  {
		
      numberOfOccurrences++;
			
      index = haystack.indexOf(needle, index + 1);
			
    
		}
    System.out.println(numberOfOccurrences);
		

	}


}