public class GPTCloneBench  {

public static void countString(String str, char searchKey)  {
	
    int occurrences = (int) str.chars().filter(ch -> ch == searchKey).count();
		
    System.out.println("Number of Occurrence of " + searchKey + " is " + occurrences + " in string " + str);
		

	}


}