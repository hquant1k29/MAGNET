public class GPTCloneBench  {

 public void filter (String [] words, String text)  {
	
    List<String> wordList = Arrays.asList(words);
		
   
    if(wordList.stream().anyMatch(text::contains)) {
		
        System.out.println (text);
			
    
		}

	}


}