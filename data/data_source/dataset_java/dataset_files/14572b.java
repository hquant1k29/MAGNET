public class GPTCloneBench  {

 boolean isPalindrome(String s)  {
	
    char[] chars = s.toCharArray();
		
    String reverseWord = "";
		
    for(int i= chars.length-1;
		 i>=0;
		 i--) {
		
        reverseWord = reverseWord+chars[i];
			
    
		}
    return s.equals(reverseWord);
		

	}


}