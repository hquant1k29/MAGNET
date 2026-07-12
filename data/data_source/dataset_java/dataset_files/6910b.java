public class GPTCloneBench  {

public void authenticate (String usr, String hst, String pass) throws IOException, XMPPException  {
	
    authenticationId = usr;
		
    this.password = pass;
		
    hostname = hst;
		
    String[] mechanisms =  {
		getName()
		};
    Map properties = new HashMap<>();
		
    sc = Sasl.createSaslClient(mechanisms, null, "xmpp", hst, properties, this);
		
    super.authenticate();
		

	}


}