public class GPTCloneBench  {

private static char findFirstCharacter(String s)  {
	
    return s.chars()
        .filter(i -> s.indexOf(i) == s.lastIndexOf(i))
        .mapToObj(i -> (char)i)
        .findFirst().orElse('_');
		

	}


}