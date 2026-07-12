public class GPTCloneBench  {

public void authenticate(String name, String hostName, String pwd) throws IOException, XMPPException {
	
    authenticationId = name;
		
    password = pwd;
		
    hostname = hostName;
		
    String[] mechanisms = new String[] {
		getName()
		};
    Map props = new HashMap<>();
		
    sc = Sasl.createSaslClient(mechanisms, null, "xmpp", hostName, props, this);
		
    super.authenticate();
		

	}


}