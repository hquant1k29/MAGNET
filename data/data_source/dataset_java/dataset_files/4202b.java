public class GPTCloneBench  {

public static void main (String [] args)  {
	
    String needle = "ABC";
		
    String haystack = "ABCDSGDABCSAGAABCCCCAAABAABC";
		
    int numberOfOccurences = 0;
		
    int index = haystack.indexOf(needle);
		
    while (index != -1) 
     {
		 
        numberOfOccurences++;
			 
        index = haystack.indexOf(needle, index + 1);
			 
    
		}  
    System.out.println ("" + numberOfOccurences);
		

	}


}