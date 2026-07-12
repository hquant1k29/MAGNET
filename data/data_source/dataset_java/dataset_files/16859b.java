public class GPTCloneBench  {

 public static boolean isAnagram(String string1, String string2)  {
	
    if (string1.length()!=string2.length()) return false;
		
    int value = 0;
		
    for (int i=0;
		 i<string1.length();
		 i++) {
		
        value = value ^ string1.charAt(i);
			
        value = value ^ string2.charAt(i);
			
    
		}
    return value == 0;
		

	}


}