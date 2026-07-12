public class GPTCloneBench  {

public static void main (String [] args)  {
	
    String original = "ABCDSGDABCSAGAABCCCCAAABAABC";
		
    String match = "ABC";
		
    int matches = 0;
		
    for (int i = 0;
		 i <= original.length() - match.length();
		 i++)  {
		
        if (original.substring(i, i + match.length()).equals(match))  {
			
            matches++;
				
        
			}
    
		}
    System.out.println(matches);
		

	}


}