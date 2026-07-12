public class GPTCloneBench  {

public static String toHexString(byte[] bytes)  {
	
       if (bytes == null) {
		
           return null;
			
       
		}
   return IntStream.range(0, bytes.length)
     .mapToObj(i -> Integer.toHexString(0xff & bytes[i]))
     .collect(Collectors.joining());
		

	}


}