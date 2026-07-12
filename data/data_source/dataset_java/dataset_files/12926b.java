public class GPTCloneBench  {

 public static void countString(String str, char searchKey)  {
	
    int occurrences = str.length() - str.replace(String.valueOf(searchKey), "").length();
		
    System.out.println("Number of Occurrence of " + searchKey + " is " + occurrences + " in string " + str);
		

	}


}