public class GPTCloneBench  {

public static void main(String[] args)  {
	
    Multiset<String> wordsMultiset = LinkedHashMultiset.create();
		
    String[] words = "AAABBBBCC".split("");
		
    wordsMultiset.addAll(Arrays.asList(words));
		
    String output = wordsMultiset.entrySet().stream()
            .filter(e -> !e.getElement().isEmpty())
            .map(e -> e.getCount() + e.getElement())
            .collect(Collectors.joining());
		
    System.out.println(output);
		

	}


}