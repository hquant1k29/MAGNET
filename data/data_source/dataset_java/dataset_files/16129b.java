public class GPTCloneBench  {

public static void main (String [] args)  {
	
    StringBuilder output = new StringBuilder();
		
    Multiset<String> wordsMultiset = HashMultiset.create ();
		
    wordsMultiset.addAll(Arrays.asList("AAABBBBCC".split("")));
		
    wordsMultiset.entrySet().stream()
            .filter(string -> !string.getElement().isEmpty())
            .forEach(string -> output.append(string.getCount()).append(string.getElement()));
		
    System.out.println (output.toString());
		

	}


}