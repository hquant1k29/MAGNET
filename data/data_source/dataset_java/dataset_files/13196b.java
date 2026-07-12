public class GPTCloneBench  {

 
public static void main(String[] args)  {
	
      LinkedHashSet<String> wordsSet = new LinkedHashSet<>(Arrays.asList("AAABBBBCC".split("")));
		
      StringBuilder output = new StringBuilder();
		
      for (String word : wordsSet)  {
		
        long count = "AAABBBBCC".chars().filter(c -> c == word.charAt(0)).count();
			
        output.append(count).append(word);
			
      
		}
      System.out.println(output);
		

	}


}