public class GPTCloneBench  {

public static void countString (String str, char value)  {
	
    long count = IntStream.range(0, str.length()).filter(i -> str.charAt(i) == value).count();
		
    System.out.println ("Number of Occurrence of " + value + " is:" + count);
		

	}


}