public class GPTCloneBench  {

  public static boolean isAnagram (String first, String second) 
 {
	 
    char[] firstCharArray = first.toLowerCase().toCharArray();
		 
    char[] secondCharArray = second.toLowerCase().toCharArray();
		 
    Arrays.sort(firstCharArray);
		 
    Arrays.sort(secondCharArray);
		 
    return Arrays.equals(firstCharArray, secondCharArray);
		 

	}


}