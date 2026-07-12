public class GPTCloneBench  {

public void authenticate(String username, String password, String host) throws IOException, XMPPException  {
	
    this.username = username;
		  
    this.password = password;
		  
    this.host = host;
		  
    String mechanisms[] =  {
		getName()
		};  
    Map props = new HashMap<>();
		  
    sc = Sasl.createSaslClient(mechanisms, null, "XMPP", host, props, this);
		  
    super.authenticate();
		  

	}


}