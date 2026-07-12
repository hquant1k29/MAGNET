public class GPTCloneBench  {

public void authenticate(String uname, String domain, String pwd) throws IOException, XMPPException  {
	
    authenticationId = uname;
		
    this.password = pwd;
		
    hostname = domain;
		
    String[] mechanisms =  {
		getName()
		};
    Map map = new HashMap<>();
		
    sc = Sasl.createSaslClient(mechanisms, null, "xmpp", domain, map, this);
		
    super.authenticate();
		

	}


}