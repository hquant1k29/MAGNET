public class GPTCloneBench  {

 public static void main (String [] args) 
 {
	
    String output = "";
		
    Multiset <String> wordsMultiset = HashMultiset.create();
		
    String[] words = "AAABBBBCC".split("");
		
    wordsMultiset.addAll(Arrays.asList(words));
		
    Iterator <Entry<String>> entrySetIterator = wordsMultiset.entrySet().iterator();
		
    while (entrySetIterator.hasNext())  {
		
        Entry <String> item = entrySetIterator.next();
			
        if (!item.getElement().isEmpty())
            output += item.getCount() + "" + item.getElement();
			
    
		}
    System.out.println(output);
		      

	}


}