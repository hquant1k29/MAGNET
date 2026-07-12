public class GPTCloneBench  {

public void filter(String[] words, String text)  {
	
    Stream.of(words).anyMatch(x -> text.toLowerCase().contains(x.toLowerCase()));
		
    System.out.println(text);
		

	}


}