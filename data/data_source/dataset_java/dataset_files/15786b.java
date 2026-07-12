public class GPTCloneBench  {

public static void countString(String str, char searchKey)  {
	
    long count = str.chars().filter(ch -> ch == searchKey).count();
		
    System.out.println(new String(new char[(int) count]).replace("\0", searchKey + "\n") +"Number of Occurrence of " + searchKey + " is " + count + " in string " + str );
		

	}


}