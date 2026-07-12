public class GPTCloneBench  {

 public static void countString(String str, char searchKey)  {
	
    int occurrences = StringUtils.countMatches(str, searchKey);
		
    System.out.println("Number of Occurrence of " + searchKey + " is " + occurrences + " in string " + str);
		

	}


}