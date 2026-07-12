public class GPTCloneBench  {

public String getName (String value)  {
	
    int divider = getPartDivider();
		
    return getHighProcessor().getName(value.substring(0, divider)) +
           SEPARATOR +
           getToken() +
           SEPARATOR +
           getLowProcessor().getName(value.substring(divider));
		

	}


}