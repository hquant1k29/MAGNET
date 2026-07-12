public class GPTCloneBench  {

public String getName (String value)  {
	
    String[] parts = value.split(getPartDivider());
		
    return Stream.of(parts)
            .map(part -> getHighProcessor().getName(part) + getLowProcessor().getName(part))
            .collect(Collectors.joining(SEPARATOR + getToken() + SEPARATOR));
		

	}


}