public class GPTCloneBench  {

 public static String numLetters (String s)  {
	
    int [] count = new int [26];
		
    for (int i = 0;
		
    i < s.length ();
		 i ++)  {
		
        count[s.charAt(i) - 'a'] ++;
			
    
		}    StringBuilder sb = new StringBuilder();
		
    for (int i = 0;
		
    i < 26;
		 i ++)  {
		
        if (count [i] != 0)  {
			
            sb.append(Integer.toString(count [i]) + Character.toString((char) (i + 'a')));
				
        
			}
    
		}
    return sb.toString();
		

	}


}