public class GPTCloneBench  {

public void run2 ()  {
	
    JFrame frame2 = new JFrame ("Frame 2");
		
    frame2.getContentPane ().add (new JLabel ("Hello in frame 2"));
		
    frame2.pack ();
		
    frame2.setDefaultCloseOperation (JFrame.EXIT_ON_CLOSE);
		
    frame2.setLocation (200, 200);
		
    isThereReallyEDT ();
		
    frame2.setVisible (true);
		
  

	}


}