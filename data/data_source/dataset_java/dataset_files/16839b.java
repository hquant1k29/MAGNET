public class GPTCloneBench  {

public static String replaceHostInUrl(String urlAsString, String newAuthority) throws MalformedURLException  {
	
    URL url = new URL(urlAsString);
		
    return new URL(url.getProtocol(), newAuthority, url.getPort(), url.getFile()).toString();
		

	}


}