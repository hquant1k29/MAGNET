public class GPTCloneBench  {

 
public boolean isAnagram(String s1, String s2)  {
	
      if (s1.length() != s2.length())  {
		
          return false;
			
      
		}
      char[] Char1 = s1.toCharArray();
		
      char[] Char2 = s2.toCharArray();
		
      Arrays.sort(Char1);
		
      Arrays.sort(Char2);
		
      return Arrays.equals(Char1, Char2);
		

	}


}