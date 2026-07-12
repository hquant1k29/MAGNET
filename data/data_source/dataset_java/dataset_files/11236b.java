public class GPTCloneBench  {

public static void main (String[] args)  {
	
    System.out.print("Enter the String: ");
		
    String text = new Scanner(System.in).nextLine();
		
    text.chars().distinct().sorted().mapToObj(c -> (char) c).forEach(System.out::print);
		

	}


}