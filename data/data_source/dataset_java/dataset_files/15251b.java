public class GPTCloneBench  {

 public static String numLetters (String s)  {
	
    int [] count = new int [26];
		
    for (char c : s.toCharArray()) count [c - 'a'] ++;
		
    StringBuilder ans = new StringBuilder();
		
    for (int i = 0;
		 i < 26;
		 i ++)  {
		
        if (count [i] != 0) ans.append(count[i]).append((char) (i + 'a'));
			
    
		}
    return ans.toString();
		

	}


}