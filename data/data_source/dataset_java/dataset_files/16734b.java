public class GPTCloneBench  {

public static String toHexString(byte bytes[]) {
	
       if (bytes == null) {
		
           return null;
			
       
		}
    return java.util.Arrays.stream(bytes)
          .mapToObj(b -> String.format("%02x", b))
          .collect(Collectors.joining());
		

	}


}