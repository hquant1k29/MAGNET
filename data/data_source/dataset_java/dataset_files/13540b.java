public class GPTCloneBench  {

private String capitalize (String s)  {
	
    if (s == null || s.isEmpty())  {
		
        return "";
			
    
		}
    return Stream.concat(Stream.of(s.substring(0,1).toUpperCase()), Stream.of(s.substring(1))).collect(Collectors.joining());
		

	}


}