public class GPTCloneBench  {

 public static void countString(String str, char value)  {
	
    int count = StringUtils.countOccurrencesOf(str, String.valueOf(value));
		
    System.out.println("Number of Occurrence of " + value + " is: " + count);
		

	}


}