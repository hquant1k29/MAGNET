public class GPTCloneBench  {

public void filter(String[] words, String text)  {
	
    Predicate<String> isWordFound = word -> text.toLowerCase().contains(word.toLowerCase());
		
    if (Arrays.stream(words).anyMatch(isWordFound)) System.out.println(text);
		

	}


}