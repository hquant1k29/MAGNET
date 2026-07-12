public class GPTCloneBench  {

public static void main(String[] args)  {
	
    Multiset<String> wordsMultiset = LinkedHashMultiset.create(Arrays.asList("AAABBBBCC".split("")));
		
    String output = wordsMultiset.entrySet().stream().map(e -> e.getCount() + "" + e.getElement()).collect(Collectors.joining());
		
    System.out.println(output);
		

	}


}