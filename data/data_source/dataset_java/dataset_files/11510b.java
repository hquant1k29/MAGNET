public class GPTCloneBench  {

public void filter(String[] words, String text)  {
	
    boolean isWordFound = Arrays.stream(words).anyMatch(word -> text.toLowerCase().contains(word.toLowerCase()));
		
    if(isWordFound) System.out.println(text);
		

	}


}