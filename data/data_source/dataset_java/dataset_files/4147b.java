public class GPTCloneBench  {

public static void main (String [] args)  {
	
    String needle = "ABC";
		
    String haystack = "ABCDSGDABCSAGAABCCCCAAABAABC";
		
    int numOfInstances = 0;
		
    int position = haystack.indexOf (needle);
		
    while (position != - 1)  {
		
        numOfInstances ++;
			
        haystack = haystack.substring (position + needle.length ());
			
        position = haystack.indexOf (needle);
			
    
		}
    System.out.println ("" + numOfInstances);
		

	}


}