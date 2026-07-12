public class GPTCloneBench  {

public static void main(String args[]) {
	
    Scanner inp = new Scanner(System.in);
		
    String str = inp.nextLine();
		
    Map<Character, Long> countMap = str.chars()
        .mapToObj(i -> (char) i)
        .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
		
    countMap.forEach((ch, count) -> System.out.println("Frequency of " + ch + "  is:   " + count));
		

	}


}