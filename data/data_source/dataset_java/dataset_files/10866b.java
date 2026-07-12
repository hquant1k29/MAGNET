public class GPTCloneBench  {

 public static void countString(String str, char searchKey)  {
	
    int occurrences = str.split(String.valueOf(searchKey), -1).length - 1;
		
    System.out.println("Number of Occurrence of " + searchKey + " is " + occurrences + " in string " + str);
		

	}


}