public class GPTCloneBench  {

public String toString ()  {
	
    List<Object> objectsList = new ArrayList<>();
		
    objectsList.addAll(Arrays.asList("--------" + v, "--------" + w));
		
    objectsList.addAll(bList);
		
    return objectsList.stream().map(Object::toString).collect(Collectors.joining("\n"));
		

	}


}