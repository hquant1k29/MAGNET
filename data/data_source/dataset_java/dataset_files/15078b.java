public class GPTCloneBench  {

 public static String numLetters (String s)  {
	
    int [] count = new int[26];
		
    for(int i = 0;
		 i < s.length();
		 i++)  {
		
        int charPos = (int) (s.charAt(i) - 'a');
			
        count[charPos]++;
			
    
		}
    StringBuilder sb = new StringBuilder();
		
    for(int i = 0;
		 i < 26;
		 i++) {
		
        if(count[i] != 0) {
			
            sb.append(count[i]).append(Character.toString((char)(i + 'a')));
				
        
			}
    
		}
    return sb.toString();
		

	}


}