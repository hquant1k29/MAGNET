public class GPTCloneBench  {

public String toString ()  {
	
    List<String> stringsList = new ArrayList<>();
		
    stringsList.add("--------" + v);
		
    stringsList.add("--------" + w);
		
    stringsList.addAll(bList.stream().map(Object::toString).collect(Collectors.toList()));
		
    return String.join("\n", stringsList);
		

	}


}