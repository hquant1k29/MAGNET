public class GPTCloneBench  {

public static void main (String [] args)  {
	
    StringBuilder output = new StringBuilder();
		
    Multiset<String> wordsMultiset = HashMultiset.create ();
		
    wordsMultiset.addAll(Arrays.asList("AAABBBBCC".split("")));
		
    for (String string : wordsMultiset.elementSet())  {
		 output.append(wordsMultiset.count(string)).append(string);
			 
		}
    System.out.println (output.toString());
		

	}


}