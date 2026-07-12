public class GPTCloneBench  {

 public static void main (String [] args) 
 {
	
    String output = "";
		
    HashMultiset <String> wordsMultiset = HashMultiset.create();
		
    String[] words = "AAABBBBCC".split("");
		
    for (String word : words)  {
		
        wordsMultiset.add(word);
			
    
		}
    Iterator<String> itemsIterator = wordsMultiset.iterator();
		
    while (itemsIterator.hasNext())  {
		
        String item = itemsIterator.next();
			
        if (!item.isEmpty())
            output += wordsMultiset.count(item) + "" + item;
			
    
		}
    System.out.println(output);
		

	}


}