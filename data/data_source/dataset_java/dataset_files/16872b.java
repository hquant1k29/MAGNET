public class GPTCloneBench  {

public static void countString(String str, char searchKey)  {
	
    System.out.println(
        "\nNumber of Occurrence of " + searchKey + " is " + str.chars().filter(c -> c == searchKey).count() + " in string " + str);
		

	}


}