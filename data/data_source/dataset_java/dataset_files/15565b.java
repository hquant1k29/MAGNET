public class GPTCloneBench  {

public static String replaceHostInUrl (String originalURL, String newAuthority) throws MalformedURLException  {
	
    URL url = new URL (originalURL);
		
    String spec = url.getPath () + ((url.getQuery () != null) ? "?" + url.getQuery () : "");
		
    URL newUrl = new URL (new URL (newAuthority), spec);
		
    return newUrl.toString ();
		

	}


}