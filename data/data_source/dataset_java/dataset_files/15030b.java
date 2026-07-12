public class GPTCloneBench  {

 public static void main(String args[])  {
	
  Scanner input = new Scanner(System.in);
		
  String str = input.nextLine();
		
  Arrays.stream(str.toLowerCase(Locale.ROOT).split(""))
        .collect(Collectors.groupingBy(c -> c, Collectors.counting()))
        .entrySet().stream().sorted(Map.Entry.comparingByKey())
        .forEach(pair -> System.out.printf("Frequency of %s is: %d%n", pair.getKey(), pair.getValue()));
		

	}


}