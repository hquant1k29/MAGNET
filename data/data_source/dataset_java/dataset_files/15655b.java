public class GPTCloneBench  {

public static String replaceHostInUrl (String originalURL, String newAuthority) throws URISyntaxException, MalformedURLException  {
	
    URI oldUri = new URI (originalURL);
		
    URI newUri = new URI (oldUri.getScheme (), oldUri.getUserInfo (), newAuthority, oldUri.getPort (), oldUri.getPath (), oldUri.getQuery (), oldUri.getFragment ());
		
    return newUri.toString ();
		

	}


}