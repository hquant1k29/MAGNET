public class GPTCloneBench  {

 public static void main(String[] args)  {
	
    String output = "";
		
    Multiset<String> wordsMultiset = ConcurrentHashMultiset.create();
		
    String[] words = "AAABBBBCC".split("");
		
    wordsMultiset.addAll(Arrays.asList(words));
		
    for(String word : wordsMultiset.elementSet())  {
		
        if (!word.isEmpty()) output += wordsMultiset.count(word) + "" + word;
			
    
		}
    System.out.println(output);
		

	}


}