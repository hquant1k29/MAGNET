public class GPTCloneBench  {

 public static void main(String args[])  {
	
  Scanner inp = new Scanner(System.in);
		
  String str = inp.nextLine();
		
  Arrays.stream(str.split(""))
        .mapToObj(String::valueOf)
        .collect(Collectors.groupingBy(s -> s, TreeMap::new, Collectors.counting()))
        .forEach((s, count) -> System.out.println("Frequency of " + s + " is: " + count));
		

	}


}