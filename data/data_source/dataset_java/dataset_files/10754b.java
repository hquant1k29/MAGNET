public class GPTCloneBench  {

 static String encrypt (String data)  {
	
    String alphabet = "abcdefghijklmnopqrstuvwxyz";
		
    String newAlphabet = "bcdefghijklmnopqrstuvwxyza";
		
    return data.chars()
               .mapToObj(c -> (char)(alphabet.indexOf(c) > -1 ? newAlphabet.charAt(alphabet.indexOf(c)) : c))
               .map(String::valueOf)
               .collect(Collectors.joining());
		

	}


}