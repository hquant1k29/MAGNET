public class GPTCloneBench  {

public static void main (String [] args)  {
	
    String needle = "ABC";
		
    String haystack = "ABCDSGDABCSAGAABCCCCAAABAABC";
		
    int numberOfOccurences = 0;
		
    int index = haystack.indexOf(needle, 0);
		 
    while (index != -1) 
     {
		
        numberOfOccurences++;
			 
        index = haystack.indexOf(needle, index + needle.length());
			
    
		}
    System.out.println ("" + numberOfOccurences);
		

	}


}