public class GPTCloneBench  {

 public static void main(String[] args)  {
	
  Scanner inp = new Scanner(System.in);
		
  String str = inp.nextLine();
		
  int[] counter = new int[256];
		
  str.chars().forEach(c -> counter[c]++);
		
  IntStream.range(0, counter.length)
           .filter(i -> counter[i] > 0)
           .mapToObj(i -> "Frequency of " + (char)i + " is: " + counter[i])
           .forEach(System.out::println);
		

	}


}