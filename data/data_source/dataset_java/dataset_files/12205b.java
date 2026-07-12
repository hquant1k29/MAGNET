public class GPTCloneBench  {

public String toString ()  {
	
    return String.join("\n", 
        "--------" + v, 
        "--------" + w,
        bList.stream().map(Object::toString).collect(Collectors.toList())
    );
		

	}


}