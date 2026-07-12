public class GPTCloneBench  {

 public static void countString(String str, char searchKey)  {
	
    long occurrences = str.codePoints().filter(c -> c == searchKey).count();
		
    System.out.println("Number of Occurrence of " + searchKey + " is " + occurrences + " in string " + str);
		

	}


}