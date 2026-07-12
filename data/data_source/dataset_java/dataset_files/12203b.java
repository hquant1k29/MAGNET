public class GPTCloneBench  {

 
public static void main(String[] args)  {
	
    String stringInput = new Scanner(System.in).nextLine();
		
    Map<Character, Integer> freq = stringInput.chars().mapToObj(c -> (char) c).collect(Collectors.toMap(c -> c, c -> 1, Integer::sum));
		
    System.out.println(freq);
		

	}


}