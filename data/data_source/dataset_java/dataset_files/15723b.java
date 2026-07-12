public class GPTCloneBench  {

public String toString ()  {
	
    List<String> list = new ArrayList<>();
		
    list.add(a.toString());
		
    list.add(b.toString());
		
    list.addAll(aList.stream().map(Object::toString).collect(Collectors.toList()));
		
    return String.join("\n", list);
		

	}


}