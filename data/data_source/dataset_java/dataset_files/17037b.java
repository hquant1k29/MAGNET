public class GPTCloneBench  {

public void filter(String[] words, String text)  {
	
    Arrays.asList(words).stream().filter(w -> text.toLowerCase().contains(w.toLowerCase())).findFirst().ifPresent(w -> System.out.println(text));
		

	}


}