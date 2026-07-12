public class GPTCloneBench  {

 
public static void main(String[] args)  {
	
      Multiset<String> wordsMultiset = HashMultiset.create(Arrays.asList("AAABBBBCC".split("")));
		
      StringBuilder output = new StringBuilder();
		
      wordsMultiset.entrySet().forEach(e ->  {
		
        if (!e.getElement().isEmpty())  {
			
          output.append(e.getCount());
				
          output.append(e.getElement());
				
        
			}
      
		});
		
      System.out.println(output.toString());
		

	}


}