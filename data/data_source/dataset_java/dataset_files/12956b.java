public class GPTCloneBench  {

public static void main (String [] args)  {
	
    StringBuilder output = new StringBuilder();
		
    Multiset <String> wordsMultiset = LinkedHashMultiset.create ();
		
    wordsMultiset.addAll (Splitter.on("").splitToList("AAABBBBCC"));
		
    wordsMultiset.stream()
            .distinct()
            .forEach(s -> output.append(wordsMultiset.count(s)).append(s));
		
    System.out.println (output);
		

	}


}