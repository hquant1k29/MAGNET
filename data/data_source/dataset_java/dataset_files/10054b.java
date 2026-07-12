public class GPTCloneBench  {

public static String replaceHostInUrl(String originalURL, String newAuthority) throws URISyntaxException, MalformedURLException  {
	
    URL url = new URL(originalURL);
		
    URL newUrl = new URL(url.getProtocol(), newAuthority, url.getPort(), url.getFile());
		
    return newUrl.toString();
		

	}


}