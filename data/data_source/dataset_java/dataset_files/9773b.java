public class GPTCloneBench  {

public boolean isAnagram (String s1, String s2)  {
	
    if (s1.length () != s2.length ()) return false;
		
    char arr1 [] = s1.toCharArray ();
		
    char arr2 [] = s2.toCharArray ();
		
    Arrays.sort (arr1);
		
    Arrays.sort (arr2);
		
    String sortedS1 = String.valueOf (arr1);
		
    String sortedS2 = String.valueOf (arr2);
		
    if (sortedS1.equals(sortedS2)) return true;
		
    else return false;
		

	}


}