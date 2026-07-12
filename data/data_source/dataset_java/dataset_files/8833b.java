public class GPTCloneBench  {

  public static void main (String [] args)  {
	
    String output = "";
		
    Multiset<String> wordsMultiset = LinkedHashMultiset.create();
		
    String[] words = "AAABBBBCC".split("");
		
    wordsMultiset.addAll(Arrays.asList(words));
		
    for (String string : wordsMultiset)  {
		
        if (! string.isEmpty()) output += wordsMultiset.count(string) + "" + string;
			
    
		}
    System.out.println(output);
		

	}


}