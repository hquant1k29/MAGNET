public class GPTCloneBench  {

 
public static void main(String[] args)  {
	
  Scanner sc = new Scanner(System.in);
		
  String str = sc.nextLine();
		
  Multiset<String> wordsMultiset = HashMultiset.create();
		
  String[] words = str.split("");
		
  wordsMultiset.addAll(Arrays.asList(words));
		
  String output = wordsMultiset.entrySet().stream()
    .filter(e -> !e.getElement().isEmpty())
    .map(e -> e.getCount() + "" + e.getElement())
    .collect(Collectors.joining());
		
  System.out.println(output);
		

	}


}