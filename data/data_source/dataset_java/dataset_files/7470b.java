public class GPTCloneBench  {

public void authenticate(String user, String host, String pass) throws IOException, XMPPException  {
	
    authenticationId = user;
		
    password = pass;
		
    hostname = host;
		
    String[] methods = new String[] {
		getName()
		};
    Map properties = new HashMap<>();
		
    sc = Sasl.createSaslClient(methods, null, "xmpp", host, properties, this);
		
    super.authenticate();
		

	}


}