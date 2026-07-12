public class GPTCloneBench  {

public static String replaceHostInUrl (String originalURL, String newAuthority) throws MalformedURLException  {
	
    URL url = new URL (originalURL);
		
    return new URL (url.getProtocol (), newAuthority, url.getPort (), url.getFile ()).toString ();
		

	}


}