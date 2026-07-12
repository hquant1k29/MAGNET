public class GPTCloneBench  {

public String toString ()  {
	
    return String.join("\n", Stream.concat(Stream.of(a, b), aList.stream().map(Object::toString)).collect(Collectors.toList()));
		

	}


}