public class GPTCloneBench  {

public boolean isAnagram(String s1, String s2)  {
	
    if (s1.length () != s2.length ()) return false;
		
    else {
		
      char[] arr1 = s1.toCharArray();
			
      char[] arr2 = s2.toCharArray();
			
      Arrays.sort(arr1);
			
      Arrays.sort(arr2);
			
      return (new String(arr1)).equals(new String(arr2));
			
    
		}

	}


}