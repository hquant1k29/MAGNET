public class GPTCloneBench  {

public static String numLetters (String s)  {
	
    int [] count = new int[26];
		
    for (int i = 0;
		 i < s.length();
		 i++)  {
		
        char c = s.charAt(i);
			
        int letterIndex = (int)(c-'a');
			        count[letterIndex]++;
			
    
		}
    String ans = "";
		
    for (int i = 0;
		 i < 26;
		 i++)  {
		
        if (count[i] != 0)  {
			
            int letterOffset = 'a';
				
            char currentLetter = (char)(letterOffset + i);
				
            
            ans += String.valueOf(count[i]) + currentLetter;
				
        
			}
    
		}
    return ans;
		

	}


}