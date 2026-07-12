public class GPTCloneBench  {

public void type(String text)  {
	
    text.chars()
         .mapToObj(i -> (char)i)
         .forEach(c -> (c <= 31 || c == 129) ? pressControlKey(c) : typeAsciiCode(c));
		

	}


}