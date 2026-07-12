public class GPTCloneBench  {

 
public static void main(String[] args)  {
	
    Multiset<String> wordsMultiset = HashMultiset.create();
		
    List<String> words = Arrays.asList("AAABBBBCC".split(""));
		
    wordsMultiset.addAll(words);
		
    String output = wordsMultiset.stream()
      .filter(e -> !e.isEmpty())
      .map(e -> wordsMultiset.count(e) + "" + e)
      .distinct()
      .collect(Collectors.joining());
		
    System.out.println(output);
		

	}


}