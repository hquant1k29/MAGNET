public class GPTCloneBench  {

 
public static void main(String[] args)  {
	
      Multiset<Character> wordsMultiset = HashMultiset.create();
		
      for (char c : "AAABBBBCC".toCharArray())  {
		
        wordsMultiset.add(c);
			
      
		}
      String output = wordsMultiset.entrySet().stream()
        .map(e -> e.getCount() + "" + e.getElement())
        .collect(Collectors.joining());
		
      System.out.println(output);
		

	}


}