public class GPTCloneBench  {

public static void main(String[] args)  {
	
    String needle = "ABC";
		
    String haystack = "ABCDSGDABCSAGAABCCCCAAABAABC";
		
    int numberOfOccurrences = 0;
		
    int index = 0;
		
    while (index < haystack.length())  {
		
        int temp = haystack.indexOf(needle, index);
			
        if (temp >= 0)  {
			
            numberOfOccurrences++;
				
            index = temp + needle.length();
				
        
			} else  {
			
            break;
				
        
			}
    
		}
    System.out.println(numberOfOccurrences);
		

	}

}