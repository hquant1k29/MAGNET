public class GPTCloneBench  {

public static void countString(String str, char searchKey)  {
	
    int count = str.split(Character.toString(searchKey), -1).length-1;
		
    System.out.println ("Number of Occurrence of " + searchKey + " is " + count + " in string " + str);
		

	}


}