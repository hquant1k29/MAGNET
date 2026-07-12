public class GPTCloneBench  {

public static void countString (String str, char value)  {
	
    int count = str.split(String.valueOf(value), -1).length - 1;
		
    System.out.println ("Number of Occurrence of " + value + " is:" + count);
		

	}


}