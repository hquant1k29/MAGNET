public class GPTCloneBench  {

 public static void countString(String str, char value)  {
	
    long count = java.util.regex.Pattern.compile(Character.toString(value), java.util.regex.Pattern.LITERAL).matcher(str).results().count();
		
    System.out.println("Number of Occurrence of " + value + " is: " + count);
		

	}


}