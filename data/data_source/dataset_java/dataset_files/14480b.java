public class GPTCloneBench  {

public static String shuffle(String text)  {
	
    List<String> letters = Arrays.asList(text.split(""));
		
    Collections.shuffle(letters);
		
    String shuffled = String.join("", letters);
		
    return shuffled;
		

	}


}