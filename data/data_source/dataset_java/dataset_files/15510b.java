public class GPTCloneBench  {

public String getName (String value)  {
	
    List<String> parts = Arrays.asList(value.split(getPartDivider()));
		
    return parts.stream()
            .map(p -> getHighProcessor().getName(p) + SEPARATOR + getToken() + getLowProcessor().getName(p))
            .collect(Collectors.joining());
		

	}


}