public class GPTCloneBench  {

public void authenticate(String user_id, String server, String pswd) throws IOException, XMPPException  {
	
    authenticationId = user_id;
		
    this.password = pswd;
		
    this.hostname = server;
		
    String[] mechanisms =  {
		getName()
		};
    Map data = new HashMap<>();
		
    sc = Sasl.createSaslClient(mechanisms, null, "xmpp", server, data, this);
		
    super.authenticate();
		

	}


}