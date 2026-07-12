public class GPTCloneBench  {

public static void main(String[] args)  {
	
    String str = new Scanner(System.in).nextLine();
		
    Map<Character, Integer> charCount = str.chars().boxed().collect(Collectors.toMap(k -> (char) k.intValue(), v -> 1, Integer::sum));
		
    System.out.println(charCount);
		

	}


}