public class GPTCloneBench  {

public static String numLetters (String s)  {
	
    int [] count = new int [26];
		
    for (int i = 0;
		
    i < s.length ();
		 i ++)  {
		
        int c = (int)s.charAt(i);
			
        count [c - 97] ++;
			
    
		}
    String ans = "";
		
    for (int i = 0;
		
    i < 26;
		 i ++)  {
		
        if (count [i] != 0)  {
			
            ans += String.valueOf (count [i]) + (char) (i + 97);
				
        
			}
    
		}
    return ans;
		

	}


}