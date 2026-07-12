public class GPTCloneBench  {

public static void main (String [] args)  {
	
    String output = "";
		
    Multiset < String > wordsMultiset = EnumMultiset.create(Arrays.asList("AAABBBBCC".split("")));
		
    wordsMultiset.entrySet().stream().filter(e -> !e.getElement().isEmpty()).forEach(e -> output += e.getCount() + "" + e.getElement());
		
    System.out.println (output);
		

	}


}