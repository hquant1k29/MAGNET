public class GPTCloneBench  {

public String toString ()  {
	
    return Stream.concat(Stream.of(a, b), aList.stream())
                 .map(Object::toString)
                 .collect(Collectors.joining("\n"));
		

	}


}