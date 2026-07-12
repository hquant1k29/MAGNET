public class GPTCloneBench  {

public static void main(String[] args)  {
	
    StringBuilder output = new StringBuilder();
		
    Multiset<String> wordsMultiset = ConcurrentHashMultiset.create();
		
    wordsMultiset.addAll(Arrays.asList("AAABBBBCC".split("")));
		
    for (String s : wordsMultiset.elementSet())  {
		
        if (!s.isEmpty()) output.append(wordsMultiset.count(s).append(s));
			
    
		}
    System.out.println(output);
		

	}


}