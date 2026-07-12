public class GPTCloneBench  {

public static void main (String [] args)  {
	
    String name = "AnuvratAnuvra";
		
    int[] alphabetCount = new int[26];
		
    for (char c : name.toCharArray())  {
		
        alphabetCount[c - 'A']++;
			
    
		}
    for (int i = 0;
		 i < 26;
		 i++)  {
		
        if (alphabetCount[i] > 1)  {
			
            System.out.println((char) (i + 'A') + ":" + alphabetCount[i]);
				
        
			}
    
		}

	}


}