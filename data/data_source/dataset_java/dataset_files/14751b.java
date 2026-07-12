public class GPTCloneBench  {

public Object[] tokenizer(String value, String[] delimeters) {
	
    return Arrays.stream(delimeters)
                 .flatMap(del -> Arrays.stream(value.split("\\" + del)))
                 .distinct()
                 .toArray();
		

	}


}