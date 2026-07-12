public class GPTCloneBench  {

public void filter (String [] words, String text)  {
	
    List<String> wordList = Arrays.asList(words);
		
    wordList.forEach(word->  {
		if(text.toLowerCase().contains(word.toLowerCase()))  {
			
            System.out.println(text);
				
            return;
				
        
			}
		});
		

	}


}