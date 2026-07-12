public class GPTCloneBench  {

 static String encrypt (String data)  {
	
    return String.valueOf(data.chars()
                              .map(c -> c >= 'a' && c <= 'y' ? c + 1 : c == 'z' ? 'a' : c)
                              .toArray());
		

	}


}