public class GPTCloneBench  {

public static String replacer(StringBuffer outBuffer)  {
	
    String re1 = "%(?![0-9a-fA-F] {
		2
		})";
		
    String re2 = "\\+";
		
    String data = outBuffer.toString().replaceAll(re1, "%25").replaceAll(re2, "%2B");
		
    try  {
		
        data = URLDecoder.decode(data, "utf-8");
			
    
		} catch (UnsupportedEncodingException e)  {
		
        e.printStackTrace();
			
    
		}
    return data;
		

	}


}