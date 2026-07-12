public class GPTCloneBench  {

 public static void countString(String str, char value)  {
	
    System.out.println("Number of Occurrence of " + value + " is: " + str.chars().filter(ch -> ch == value).count());
		

	}


}