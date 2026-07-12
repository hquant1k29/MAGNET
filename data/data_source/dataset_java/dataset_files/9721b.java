public class GPTCloneBench  {

public boolean isAnagram (String s1, String s2)  {
	
    if (s1.length () != s2.length ()) return false;
		
    char arr1 [] = s1.toCharArray ();
		
    char arr2 [] = s2.toCharArray ();
		
    Arrays.sort (arr1);
		
    Arrays.sort (arr2);
		
    String str1 = String.valueOf (arr1);
		
    String str2 = String.valueOf (arr2);
		
    System.out.println (str1);
		
    System.out.println (str2);
		
    if (str1.equals (str2)) return true;
		
    else return false;
		

	}


}