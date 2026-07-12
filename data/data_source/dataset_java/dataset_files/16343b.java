public class GPTCloneBench  {

 public static void main(String[] args)  {
	 
    String output = "";
		
    Multiset<String> wordsMultiset = ImmutableMultiset.copyOf(Arrays.asList("AAABBBBCC".split("")));
		
    for(String word : wordsMultiset.elementSet())  {
		
        if (!word.isEmpty()) output += wordsMultiset.count(word) + "" + word;
			
    
		}
    System.out.println(output);
		

	}


}