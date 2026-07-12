public class GPTCloneBench  {

 static String encrypt (String data)  {
	
    return data.chars()
               .map(c -> c != 'z' && c>= 'a' && c<= 'y' ? c + 1 : c == 'z' ? 'a' : c)
               .collect(StringBuilder::new, StringBuilder::appendCodePoint, StringBuilder::append)
               .toString();
		

	}


}