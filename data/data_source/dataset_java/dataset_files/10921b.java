public class GPTCloneBench  {

public void filter (String [] words, String text)  {
	
    List<String> wordList = Arrays.asList(words);
		
    Iterator<String> wordIterator = wordList.iterator();
		
    while(wordIterator.hasNext()) {
		
        String word = wordIterator.next();
			
        if(text.toLowerCase().contains(word.toLowerCase())) {
			
            System.out.println(text);
				
            break;
				
        
			}
    
		}

	}


}