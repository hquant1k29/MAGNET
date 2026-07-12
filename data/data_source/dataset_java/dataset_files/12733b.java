public class GPTCloneBench  {

public String nthShortWord (String [] words, int n)  {
	
    List<String> shortWords = Arrays.stream(words).filter(word -> word.length() <= 3).collect(Collectors.toList());
		
    return (n <= shortWords.size()) ? shortWords.get(n - 1) : "notFound";
		

	}


}