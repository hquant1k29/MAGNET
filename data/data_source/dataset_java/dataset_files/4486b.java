public class GPTCloneBench  {

public void run ()  {
	
    JLabel l = new JLabel (new ImageIcon (bi));
		
    Border twoPartBorder = new CompoundBorder (new EtchedBorder (), new EmptyBorder (15, 15, 15, 15));
		
    Border threePartBorder = new CompoundBorder (twoPartBorder, new EmptyBorder (15, 15, 15, 15));
		
    l.setBorder (threePartBorder);
		
    JFrame f = new JFrame ("Three Part Border");
		
    f.setDefaultCloseOperation (JFrame.DISPOSE_ON_CLOSE);
		
    f.setContentPane (l);
		
    f.pack ();
		
    f.setLocationByPlatform (true);
		
    f.setVisible (true);
		

	}


}