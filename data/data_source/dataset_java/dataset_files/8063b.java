public class GPTCloneBench  {

public void run ()  {
	
    JLabel l = new JLabel (new ImageIcon (bi));
		
    l.setBorder(new CompoundBorder(new CompoundBorder(new EtchedBorder(), new EmptyBorder(15, 15, 15, 15)), new MatteBorder(15, 15, 15, 15, Color.BLUE)));
		
    JFrame f = new JFrame ("Three Part Border");
		
    f.getContentPane().add (l, BorderLayout.WEST);
		
    f.pack ();
		
    f.setLocationByPlatform (true);
		
    f.setVisible (true);
		
    f.setDefaultCloseOperation (JFrame.DISPOSE_ON_CLOSE);
		

	}


}