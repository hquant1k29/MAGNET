public class GPTCloneBench  {

public static String replaceHostInUrl (String originalURL, String newAuthority) throws URISyntaxException, MalformedURLException  {
	
    URI uri = new URI (originalURL).resolve (newAuthority + new URI (originalURL).getPath ());
		
    return uri.toString ();
		

	}


}