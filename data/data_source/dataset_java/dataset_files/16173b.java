public class GPTCloneBench  {

public static void main (String [] args)  {
	
        String txt = "ABCDSGDABCSAGAABCCCCAAABAABC";
		
        String pat = "ABC";
		
        int counter = 0;
		
        for (int i = 0;
		 i <= txt.length() - pat.length();
		 i++)  {
		
            if (txt.substring(i, i+pat.length()).equals(pat))  {
			
            counter ++ ;
				
            
			}
        
		}
        System.out.println(counter);
		

	}


}