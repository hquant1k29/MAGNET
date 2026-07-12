public class GPTCloneBench  {

public static void countString(String str, char searchKey)  {
	
    System.out.println(
        "\nNumber of Occurrence of " + searchKey + " is " + str.split(String.valueOf(searchKey), -1).length-1 + " in string " + str);
		

	}


}