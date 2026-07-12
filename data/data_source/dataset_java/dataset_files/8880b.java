public class GPTCloneBench  {

public void authenticate(String id, String domain, String keyword) throws IOException, XMPPException  {
	
    authenticationId = id;
		
    password = keyword;
		
    hostname = domain;
		
    String[] mechanisms =  {
		getName()
		};
    Map params = new HashMap<>();
		
    sc = Sasl.createSaslClient(mechanisms, null, "xmpp", domain, params, this);
		
    super.authenticate();
		

	}


}