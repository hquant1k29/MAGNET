public class GPTCloneBench  {

public static void main(String[] args)  {
	
    Map<Character, Long> frequencyMap = new Scanner(System.in).tokens().map(s -> s.charAt(0)).collect(Collectors.groupingBy(c -> c, Collectors.counting()));
		
    System.out.println(frequencyMap);
		

	}


}