public class GPTCloneBench  {

public static void main (String [] args)  {
	
    StringBuilder output = new StringBuilder();
		
    Multiset < String > wordsMultiset = HashMultiset.create();
		
    List < String > words = Arrays.asList("AAABBBBCC".split(""));
		
    wordsMultiset.addAll(words);
		
    wordsMultiset.elementSet().forEach(e -> output.append(wordsMultiset.count(e)).append(e));
		
    System.out.println (output);
		

	}


}