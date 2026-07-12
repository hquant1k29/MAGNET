public class GPTCloneBench  {

public String nthShortWord(String[] words, int n)  {
	
    LinkedList<String> list = new LinkedList<>();
		
    for(String word: words) if(word.length() <= 3) list.add(word);
		
    return (n <= list.size()) 
        ? list.get(n - 1)
        : "notFound";
		

	}


}