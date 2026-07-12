public class GPTCloneBench  {

 public static void main(String args[])  {
	
  Scanner inp = new Scanner(System.in);
		
  String str = inp.nextLine();
		
  Stream.of(str.split(""))
        .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
        .forEach((k, v) -> System.out.println("Frequency of " + k + " is: " + v));
		

	}


}