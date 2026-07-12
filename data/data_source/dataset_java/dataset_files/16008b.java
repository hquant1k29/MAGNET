public class GPTCloneBench  {

 static String encrypt(String data)  {
	
    return data.chars()
               .mapToObj(c -> c >= 'a' && c <= 'y' ? (char)(c + 1) : c == 'z' ? 'a' : (char)c)
               .map(String::valueOf)
               .collect(Collectors.joining());
		

	}


}