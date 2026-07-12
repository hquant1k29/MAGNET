public class GPTCloneBench  {

public static String toHexString(byte[] bytes)  {
	
    return Arrays.stream(bytes)
            .mapToObj(b -> String.format("%02X", b))
            .collect(Collectors.joining());
		

	}


}