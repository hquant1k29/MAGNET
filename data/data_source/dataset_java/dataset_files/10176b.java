public class GPTCloneBench  {

public static void main(String[] args)  {
	
    Multiset<String> wordsMultiset = HashMultiset.create();
		
    Collections.addAll(wordsMultiset, "AAABBBBCC".split(""));
		
    String output = wordsMultiset.entrySet().stream()
            .filter(e -> !e.getElement().isEmpty())
            .map(e -> e.getCount() + e.getElement())
            .collect(Collectors.joining());
		
    System.out.println(output);
		

	}


}