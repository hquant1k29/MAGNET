public class GPTCloneBench  {

public String nthShortWord (String [] words, int n)  {
	
    ArrayList<String> shortWords = new ArrayList<>();
		
    for (String word : words)  {
		
        if (word.length() <= 3) shortWords.add(word);
			
    
		}
    return (n <= shortWords.size()) ? shortWords.get(n - 1) : "notFound";
		

	}


}