public class GPTCloneBench  {

public static void countString (String str, char searchKey)  {
	
    Stream<Character> stream = str.chars().mapToObj(c -> (char)c);
		
    long count = stream.filter(c -> c == searchKey).count();
		
    System.out.println ("Number of Occurrence of " + searchKey + " is " + count + " in string " + str);
		

	}


}