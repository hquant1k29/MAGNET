public class GPTCloneBench  {

public void authenticate(String user, String host, String pwd) throws IOException, XMPPException  {
	
    authenticationId = user;
		
    this.password = pwd;
		
    hostname = host;
		
    String[] mechanisms =  {
		getName()
		};
    Map props = new HashMap<>();
		
    sc = Sasl.createSaslClient (mechanisms, null, "xmpp", host, props, this);
		
    super.authenticate();
		

	}


}