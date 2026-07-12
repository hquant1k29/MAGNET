public class GPTCloneBench  {

 public static void countString(String str, char value) {
	
    long count = str.chars().mapToObj(c -> (char) c).filter(ch -> ch == value).count();
		
    System.out.println("Number of Occurrence of "+ value+ " is: "+count);
		

	}


}