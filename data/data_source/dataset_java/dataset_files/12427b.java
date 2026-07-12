public class GPTCloneBench  {

public static void main(String[] args)  {
	
    String needle = "ABC";
		
    String haystack = "ABCDSGDABCSAGAABCCCCAAABAABC";
		
    int numberOfOccurrences = 0;
		
    for (int index=0;
		 index<haystack.length();
		 index++)  {
		
        int temp = haystack.indexOf(needle, index);
			
        if (temp >= 0)  {
			
            numberOfOccurrences++;
				
            index = temp;
				
        
			}
    
		}
    System.out.println(numberOfOccurrences);
		

	}

}