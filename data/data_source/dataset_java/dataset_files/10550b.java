public class GPTCloneBench  {

public static void countString (String str, char value)  {
	
    int count = (int) str.chars().filter(ch -> ch == value).count();
		
    System.out.println ("Number of Occurrence of " + value + " is:" + count);
		

	}


}