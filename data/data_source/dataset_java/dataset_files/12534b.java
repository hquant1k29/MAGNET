public class GPTCloneBench  {

public String getName(String value) {
	
    String[] parts = partitionString(value);
		
    String high = getUpperProcessor().getName(parts[0]);
		
    String low = getLowerProcessor().getName(parts[1]);
		
    return generateName(high, low);
		

	}


}