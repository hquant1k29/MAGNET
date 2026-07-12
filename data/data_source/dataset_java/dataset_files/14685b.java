public class GPTCloneBench  {

 public static String numLetters (String s)  {
	
    int [] count = new int [256];
		       
    for (int i = 0;
		 i < s.length ();
		 i ++) count [s.charAt (i)]++;
		         
    StringBuilder ans = new StringBuilder();
		        
    for (char i = 'a';
		 i <= 'z';
		 i ++)
        if(count[i] != 0) ans.append(count[i]).append(i);
		
    return ans.toString();
		

	}


}