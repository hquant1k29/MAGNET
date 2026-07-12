public class GPTCloneBench  {

 public static String numLetters(String s)  {
	
    int [] count = new int[26];
		
    for(int i = 0;
		 i < s.length();
		 i++)  {
		
        count[s.charAt(i) - 'a']++;
			
    
		}
    String ans = "";
		
    for (int i = 0;
		 i < 26;
		 i++)  {
		
        if(count[i] != 0)  {
			
            ans += Integer.toString(count[i]);
				
            ans += (char) (i + 'a');
				
        
			}
    
		}
    return ans;
		

	}


}