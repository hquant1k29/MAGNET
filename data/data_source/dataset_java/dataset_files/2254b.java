public class GPTCloneBench  {

public static void main (String args [])  {
	
	try  {
		
		URLBuilder url = new URLBuilder ();
			
		System.out.println (url.toString ());
			
		url.setFragment ("Frag123");
			
		System.out.println (url.toString ());
			
		url.setHost ("google.com");
			
		System.out.println (url.toString ());
			
		url.addPath ("A123Path");
			
		System.out.println (url.toString ());
			
		url.addPath ("AnoPath");
			
		System.out.println (url.toString ());
			
		url.addQuery ("queryA", "paramA");
			
		System.out.println (url.toString ());
			
		url.addQuery ("queryB", "paramB");
			
		System.out.println (url.toString ());
			
		url.addQuery ("name", new File ("NewFile.txt"));
			
		System.out.println (url.toString ());
			
	
		} catch (Throwable t)  {
		
		t.printStackTrace (System.err);
			
	
		}

	}


}