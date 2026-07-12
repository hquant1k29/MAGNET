public class GPTCloneBench  {

 public static void main (String [] args) 
 {
	
    String output = "";
		
    HashMultiset <String> wordsMultiset = HashMultiset.create();
		
    for (String string : "AAABBBBCC".split(""))  {
		
        wordsMultiset.add(string);
			
    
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