public class GPTCloneBench  {

 public static String numLetters (String s)  {
	
    int [] count = new int [26];
		
    for (char ch : s.toCharArray())  {
		
        count[ch - 'a'] ++;
			
    
		}    StringBuilder sb = new StringBuilder();
		
    for (int i = 0;
		
    i < 26;
		 i ++)  {
		
        if (count [i] != 0)  {
			
            sb.append(count [i]).append((char) (i + 'a'));
				
        
			}
    
		}
    return sb.toString();
		

	}


}