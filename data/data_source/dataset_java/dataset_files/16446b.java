public class GPTCloneBench  {

public String getName(String value)  {
	
    return Stream.of(getHighProcessor().getName(value.length() > getPartDivider() ? value.substring(0, value.length() - getPartDivider()) : ""),
            getToken(),
            getLowProcessor().getName(value.length() > getPartDivider() ? value.substring(value.length() - getPartDivider()) : value))
            .filter(s -> !s.isEmpty())
            .collect(Collectors.joining(SEPARATOR));
		

	}


}