public class GPTCloneBench  {

public String toString()  {
	
    return Stream.concat(
        Stream.of(v, w).map(s -> "--------" + s),
        bList.stream()
    ).collect(Collectors.joining("\n"));
		

	}


}