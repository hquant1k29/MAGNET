public class GPTCloneBench  {

public String toString ()  {
	
    return String.format("--------%s\n--------%s\n%s",
        v, 
        w, 
        bList.stream().map(Object::toString).collect(Collectors.joining("\n"))
    );
		

	}


}