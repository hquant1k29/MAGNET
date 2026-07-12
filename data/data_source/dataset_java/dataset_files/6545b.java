public class GPTCloneBench  {

 
public static void main(String[] args)  {
	
      Multiset<String> wordsMultiset = HashMultiset.create();
		
      String output = "";
		
      for (String word : "AAABBBBCC".split(""))  {
		
        wordsMultiset.add(word);
			
      
		}
      for (Entry<String> string : wordsMultiset.entrySet())  {
		
        if (!string.getElement().isEmpty())
          output += string.getCount() + "" + string.getElement();
			
      
		}
      System.out.println(output);
		

	}


}