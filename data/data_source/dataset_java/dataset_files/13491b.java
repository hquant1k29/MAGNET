public class GPTCloneBench  {

public static String replaceHostInUrl(String url, String newAuthority) throws URISyntaxException, MalformedURLException  {
	
    URI oldUri = new URI(url);
		
    URI newUri = new URI(oldUri.getScheme(), oldUri.getUserInfo(), newAuthority, oldUri.getPort(), oldUri.getPath(), oldUri.getQuery(), oldUri.getFragment());
		
    return newUri.toURL().toString();
		

	}


}