public class GPTCloneBench  {

public static String replaceHostInUrl (String originalURL, String newAuthority) throws URISyntaxException, MalformedURLException  {
	
    URI uri = new URI (originalURL);
		
    URI newURI = new URI (uri.getScheme ().toLowerCase (Locale.US), uri.getUserInfo (), newAuthority, uri.getPort (), uri.getPath (), uri.getQuery (), uri.getFragment ());
		
    return newURI.toString ();
		

	}


}