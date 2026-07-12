public class GPTCloneBench  {

public void run ()  {
	
    WhiteSpace ws = new WhiteSpace ();
		
    Container gui = ws.getGui ();
		
    JFrame f = new JFrame ("White (Blue Red) Space");
		
    f.add (gui);
		
    f.setDefaultCloseOperation (JFrame.DISPOSE_ON_CLOSE);
		
    f.setSize(400, 300);
		
    f.setVisible (true);
		

	}


}