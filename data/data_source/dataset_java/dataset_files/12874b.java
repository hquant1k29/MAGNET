public class GPTCloneBench  {

 public static void main(String[] args)   {
	
  Scanner inp = new Scanner(System.in);
		
  String str = inp.nextLine();
		
  str.chars().boxed().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
     .forEach((k, v) -> System.out.println("Frequency of " + (char) k.intValue() + " is: " + v));
		

	}


}