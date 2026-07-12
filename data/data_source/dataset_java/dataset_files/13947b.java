public class GPTCloneBench  {

public void shuffle(String input)  {
	
    List<Character> characters = input.chars().mapToObj(c -> (char) c).collect(Collectors.toList());
		
    Collections.shuffle(characters);
		
    String result = characters.stream().map(String::valueOf).collect(Collectors.joining());
		
    System.out.println(result);
		

	}


}