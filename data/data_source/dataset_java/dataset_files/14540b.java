public class GPTCloneBench  {

  public static boolean isPalindrome (String str)  {
	
    str = str.toUpperCase ();
		
    char [] strChars = str.toCharArray ();
		
   char[] reversedStrChars = new char[strChars.length];
		
    int j= strChars.length - 1;
		
    for (int i = 0;
		 i < strChars.length;
		 i++)  {
		
        reversedStrChars[i] = strChars[j--];
			
    
		}
    return Arrays.equals(strChars, reversedStrChars);
		

	}


}