public class GPTCloneBench  {

 public static void countString(String str, char value)  {
	
    long count = str.chars().filter(ch -> ch == value).summaryStatistics().getCount();
		
    System.out.println("Number of Occurrence of " + value + " is: " + count);
		

	}


}