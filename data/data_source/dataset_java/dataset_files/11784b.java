public class GPTCloneBench  {

public static void countString(String str, char searchKey)  {
	
    int count = (int) str.codePoints().filter(ch -> ch == searchKey).count();
		
    System.out.println ("Number of Occurrence of " + searchKey + " is " + count + " in string " + str);
		

	}


}