public class GPTCloneBench  {

public void run ()  {
	
    JLabel l = new JLabel (new ImageIcon (bi));
		
    l.setBorder(new CompoundBorder(new CompoundBorder(new MatteBorder(15, 15, 15, 15, Color.RED), new EtchedBorder()), new EmptyBorder(15, 15, 15, 15)));
		
    JFrame f = new JFrame ("Three Part Border");
		
    f.getContentPane().add (l, BorderLayout.EAST);
		
    f.pack ();
		
    f.setLocationByPlatform (true);
		
    f.setVisible (true);
		
    f.setDefaultCloseOperation (JFrame.DISPOSE_ON_CLOSE);
		

	}


}