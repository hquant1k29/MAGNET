public class GPTCloneBench  {

 public static void main(String[] args)  {
	
    String output = "";
		
    Multiset<String> wordsMultiset = TreeMultiset.create();
		
    wordsMultiset.addAll(Arrays.asList("AAABBBBCC".split("")));
		
    for(String string : wordsMultiset)  {
		
        if (! string.isEmpty()) output += wordsMultiset.count(string) + "" + string;
			
    
		}
    System.out.println(output);
		

	}


}