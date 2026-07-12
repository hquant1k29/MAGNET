public class GPTCloneBench  {

 public static void main(String args[])  {
	
  Scanner inp = new Scanner(System.in);
		
  String str = inp.nextLine();
		
  Map<Character, Long> charCountMap = str.chars().mapToObj(c -> (char)c)
                                              .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
		
  charCountMap.forEach((k, v) -> System.out.println("Frequency of " + k + " is: " + v));
		

	}


}