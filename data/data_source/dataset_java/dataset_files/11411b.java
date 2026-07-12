public class GPTCloneBench  {

public static void main(String[] args)  {
	
    System.out.print("Enter the String: ");
		
    String str = new Scanner(System.in).nextLine();
		
    List<Character> distinctChars = str.chars().distinct()
        .sorted()
        .mapToObj(c -> (char)c)
        .collect(Collectors.toList());
		
    distinctChars.forEach(System.out::print);
		

	}


}