public class GPTCloneBench  {

public void run ()  {
	
    JLabel l = new JLabel (new ImageIcon (bi));
		
    l.setBorder(new CompoundBorder(new CompoundBorder(new EmptyBorder(15, 15, 15, 15), new LoweredSoftBevelBorder()), new EmptyBorder(15, 15, 15, 15)));
		
    JFrame f = new JFrame ("Three Part Border");
		
    f.add (l);
		
    f.pack ();
		
    f.setLocationRelativeTo (null);
		
    f.setVisible (true);
		
    f.setDefaultCloseOperation (JFrame.EXIT_ON_CLOSE);
		

	}


}