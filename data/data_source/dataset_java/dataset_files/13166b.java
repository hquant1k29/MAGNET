public class GPTCloneBench  {

public static void main (String[] args)  {
	
    System.out.print("Enter the String: ");
		
    String inputText = new Scanner(System.in).nextLine();
		
    inputText.chars().distinct().sorted().forEach(c -> System.out.print((char) c));
		

	}


}