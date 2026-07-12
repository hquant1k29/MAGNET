public class GPTCloneBench  {

public String getName(String input) {
	
        List<String> parts = breakInput(input);
		
        String high = getHighProcessor().getName(parts.get(0));
		
        String low = getLowProcessor().getName(parts.get(1));
		
        return buildOutput(high, low);
		

	}


}