public class GPTCloneBench  {

public void run ()  {
	
    WhiteSpace ws = new WhiteSpace ();
		
    Container gui = ws.getGui ();
		
    JFrame f = new JFrame ("Black (Green Red) Space");
		
    f.add (gui);
		
    f.setDefaultCloseOperation (JFrame.DISPOSE_ON_CLOSE);
		
    f.setLocationRelativeTo(null);
		
    f.setResizable (true);
		
    f.pack ();
		
    f.setVisible (true);
		

	}


}