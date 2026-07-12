public class GPTCloneBench  {

 public static void countString(String str, char value)  {
	
    long count = str.length() - str.replace(String.valueOf(value), "").length();
		
    System.out.println("Number of Occurrence of " + value + " is: " + count);
		

	}


}