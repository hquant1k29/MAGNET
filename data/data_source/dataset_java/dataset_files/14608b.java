public class GPTCloneBench  {

 public static String toHexString(byte[] bytes)  {
	
    return java.nio.ByteBuffer.wrap(bytes).asCharBuffer().toString();
		

	}


}