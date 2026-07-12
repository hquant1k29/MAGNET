public class GPTCloneBench  {

public static boolean isAnagram(String first, String second)  {
	
    first = first.toLowerCase().replaceAll("\\s", "");
		
    second = second.toLowerCase().replaceAll("\\s", "");
		
    if (first.length() != second.length()) return false;
		
    char[] firstArray = first.toCharArray();
		
    char[] secondArray = second.toCharArray();
		
    Arrays.sort(firstArray);
		
    Arrays.sort(secondArray);
		
    return Arrays.equals(firstArray, secondArray);
		

	}


}