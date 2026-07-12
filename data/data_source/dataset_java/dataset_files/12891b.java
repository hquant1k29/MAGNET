public class GPTCloneBench  {

static String shuffle (String text)  {
	
    List<String> stringList = new ArrayList<>(Arrays.asList(text.split("")));
		
    Collections.shuffle(stringList);
		
    return String.join("", stringList);
		

	}


}