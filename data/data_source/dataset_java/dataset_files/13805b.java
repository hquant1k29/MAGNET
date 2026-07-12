public class GPTCloneBench  {

 public String getName(String value) {
	
    int index = Math.min(value.length(), getPartDivider());
		
    return formatName(value.substring(0, index), value.substring(index));
		

	}


}