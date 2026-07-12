public class GPTCloneBench  {

public static void main(String[] args)  {
	
    System.out.println("AAABBBCC".chars().mapToObj(i -> (char)i + "" + 1).collect(Collectors.joining()));
		

	}


}