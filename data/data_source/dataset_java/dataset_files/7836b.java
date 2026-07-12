public class GPTCloneBench  {

public void run ()  {
	
    JLabel l = new JLabel (new ImageIcon (bi));
		
    l.setBorder(new CompoundBorder(new CompoundBorder(new BevelBorder(BevelBorder.RAISED), new EmptyBorder(15, 15, 15, 15)), new EtchedBorder()));
		
    JFrame f = new JFrame ("Three Part Border");
		
    f.getContentPane().add (l, BorderLayout.CENTER);
		
    f.pack ();
		
    f.setLocationByPlatform (true);
		
    f.setVisible (true);
		
    f.setDefaultCloseOperation (JFrame.DISPOSE_ON_CLOSE);
		

	}


}