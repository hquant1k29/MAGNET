public class GPTCloneBench  {

 public static String numLetters (String s) {
	
    String ans = "";
		
    int [] count = new int[26];
		
    for(int i = 0;
		 i < s.length();
		 i++)  {
		
        int charPos = (int) (s.charAt(i) - 'a');
			
        count[charPos]++;
			
    
		}
    for(int i = 0;
		 i < 26;
		 i++) {
		
        if(count[i] != 0)
            ans += Integer.toString(count[i]) + Character.toString((char) (i + 'a'));
			
    
		}
    return ans;
		

	}


}