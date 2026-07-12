public class GPTCloneBench  {

public String getName(String value)  {
	
    int divider = getPartDivider();
		
    int index = divider > value.length() ? value.length() : value.length() - divider;
		
    Function<String, String> name = v -> v.isEmpty() ? "" : v.equals(getHighProcessor().getName(v)) ? getHighProcessor().getName(v) + SEPARATOR + getToken() : getLowProcessor().getName(v);
		
    return name.apply(value.substring(0, index)) +  name.apply(value.substring(index));
		

	}


}