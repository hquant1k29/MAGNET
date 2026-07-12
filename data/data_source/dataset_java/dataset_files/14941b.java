public class GPTCloneBench  {

public static String replaceHostInUrl (String originalURL, String newAuthority) throws URISyntaxException, MalformedURLException  {
	
    URI uri = new URI (originalURL);
		
    uri = new URI (uri.getScheme (), uri.getUserInfo (), newAuthority, uri.getPort (), uri.getPath (), uri.getQuery (), uri.getFragment ());
		
    URL url = uri.toURL ();
		
    return url.toString ();
		

	}


}