public class GPTCloneBench  {

public static String shuffle(String text) {
	
    String[] arr = text.split("");
		
    List<String> list = Arrays.asList(arr);
		
    Collections.shuffle(list);
		
    return list.stream().collect(Collectors.joining());
		

	}


}