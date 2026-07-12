public class GPTCloneBench  {

// Implementation 9
public void type(String text)  {
	
    text.chars().mapToObj(c -> (char) c).forEach(this::pressOrType);
		

	}


}