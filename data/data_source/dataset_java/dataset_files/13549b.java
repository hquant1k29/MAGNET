public class GPTCloneBench  {

static String shuffle (String text)  {
	
    List<String> letters = Arrays.asList(text.split(""));
		
    Collections.shuffle(letters);
		
    return letters.stream().collect(Collectors.joining());
		

	}


}