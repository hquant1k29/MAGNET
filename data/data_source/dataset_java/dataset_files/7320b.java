public class GPTCloneBench  {

 public static String numLetters (String s)  {
	
    int [] count = new int [26];
		
    for (char ch : s.toCharArray())  {
		
        count[ch - 'a'] ++;
			
    
		}    String ans = "";
		
    for (int i = 0;
		
    i < 26;
		 i ++)  {
		
        if (count [i] != 0)  {
			
            ans += count [i] + Character.toString((char) (i + 'a'));
				
        
			}
    
		}
    return ans;
		

	}


}