public class GPTCloneBench  {

public String getName(String value)  {
	
    StringBuffer buffer = new StringBuffer();
		
    int index = value.length() > getPartDivider() ? value.length() - getPartDivider() : 0;
		
    buffer.append(getHighProcessor().getName(value.substring(0, index)));
		
    buffer.append(getToken());
		
    buffer.append(getLowProcessor().getName(value.substring(index)));
		
    return buffer.toString().replaceAll(" +" + SEPARATOR, "");
		

	}


}