public class GPTCloneBench  {

public static void countString (String str, char value)  {
	
    long count = str.codePoints().filter(ch -> ch == value).count();
		
    System.out.println ("Number of Occurrence of " + value + " is:" + count);
		

	}


}