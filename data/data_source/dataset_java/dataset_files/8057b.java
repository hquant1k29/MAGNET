public class GPTCloneBench  {

 public static void main(String[] args)  {
	
    String output = "";
		
    Multiset<String> wordsMultiset = Sets.newConcurrentHashMultiset();
		
    String[] words = "AAABBBBCC".split("");
		
    wordsMultiset.addAll(Arrays.asList(words));
		
    Iterator<String> iterator = wordsMultiset.iterator();
		
    while(iterator.hasNext())  {
		
        String string = iterator.next();
			
        if (! string.isEmpty()) output += wordsMultiset.count(string) + "" + string;
			
    
		}
    System.out.println(output);
		

	}


}