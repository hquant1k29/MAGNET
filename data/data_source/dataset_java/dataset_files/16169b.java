public class GPTCloneBench  {

 public static void main (String [] args)
 {
	
    String output = "";
		
    Multiset<String> wordsMultiset = HashMultiset.create();
		
    for (Character character : "AAABBBBCC".toCharArray())  {
		
        wordsMultiset.add(character.toString());
			
    
		}
    for (String string : wordsMultiset.elementSet())  {
		
        if (!string.isEmpty())
            output += wordsMultiset.count(string) + "" + string;
			
    
		}
    System.out.println(output);
		

	}


}