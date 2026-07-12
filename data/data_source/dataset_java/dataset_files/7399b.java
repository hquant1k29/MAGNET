public class GPTCloneBench  {

 
public static void main(String[] args)  {
	
      StringBuilder output = new StringBuilder();
		
      Multiset<String> wordsMultiset = HashMultiset.create();
		
      String[] words = "AAABBBBCC".split("");
		
      wordsMultiset.addAll(Arrays.asList(words));
		
      for (Entry<String> string : wordsMultiset.entrySet())  {
		
        if (!string.getElement().isEmpty())
          output.append(string.getCount()).append(string.getElement());
			
      
		}
      System.out.println(output);
		

	}


}