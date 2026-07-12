public class GPTCloneBench  {

public void filter(String[] words, String text)  {
	
    Optional<String> word = Arrays.stream(words)
            .filter(w -> text.toLowerCase().contains(w.toLowerCase()))
            .findFirst();
		    word.ifPresent(w -> System.out.println(text));
		

	}


}