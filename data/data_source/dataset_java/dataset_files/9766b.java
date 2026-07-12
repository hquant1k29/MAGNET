public class GPTCloneBench  {

public boolean isAnagram (String s1, String s2)  {
	
    if (s1.length () != s2.length ()) return false;
		
    char arr1 [] = s1.toCharArray ();
		
    char arr2 [] = s2.toCharArray ();
		
    Arrays.sort (arr1);
		
    Arrays.sort (arr2);
		
    String sorted1 = String.join ("", arr1);
		
    String sorted2 = String.join ("", arr2);
		
    System.out.println (sorted1);
		
    System.out.println (sorted2);
		
    if (sorted1.equals (sorted2)) return true;
		
    else return false;
		

	}


}