public class GPTCloneBench  {

public void run ()  {
	
    JLabel l = new JLabel (new ImageIcon (bi));
		
    l.setBorder(new CompoundBorder(new CompoundBorder(new EmptyBorder(15, 15, 15, 15), new SoftBevelBorder(BevelBorder.LOWERED)), new EtchedBorder()));
		
    JFrame f = new JFrame ("Three Part Border");
		
    f.getContentPane().add (l, BorderLayout.SOUTH);
		
    f.pack ();
		
    f.setLocationByPlatform (true);
		
    f.setVisible (true);
		
    f.setDefaultCloseOperation (JFrame.DISPOSE_ON_CLOSE);
		

	}


}