public class GPTCloneBench  {

public void run ()  {
	
    JLabel l = new JLabel (new ImageIcon (bi));
		
    l.setBorder(new CompoundBorder(new CompoundBorder(new EmptyBorder(15, 15, 15, 15), new TitledBorder("Title")), new EmptyBorder(15, 15, 15, 15)));
		
    JFrame f = new JFrame ("Three Part Border");
		
    f.setContentPane (l);
		
    f.pack ();
		
    f.setLocation (100, 100);
		
    f.setVisible (true);
		
    f.setDefaultCloseOperation (JFrame.EXIT_ON_CLOSE);
		

	}


}