public class GPTCloneBench  {

 public static void main (String [] args)
 {
	
    String output = "";
		
    HashMultiset<String> wordsMultiset = HashMultiset.create();
		
    for (Character character : "AAABBBBCC".toCharArray())  {
		
        wordsMultiset.add(character.toString());
			
    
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