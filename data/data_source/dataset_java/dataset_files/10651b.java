public class GPTCloneBench  {

public static void main (String [] args)  {
	
    StringBuilder output = new StringBuilder();
		
    Multiset < String > wordsMultiset = TreeMultiset.create(Arrays.asList("AAABBBBCC".split("")));
		
    wordsMultiset.entrySet().forEach(e -> output.append(e.getCount()).append(e.getElement()));
		
    System.out.println (output);
		

	}


}