public class GPTCloneBench  {

 public static void main (String Args[])  {
	
	JFrame platform = new JFrame ();
		
	platform.setDefaultCloseOperation (JFrame.DO_NOTHING_ON_CLOSE);
		
	platform.setSize (800, 800);
		
	platform.setVisible (true);
		
	JLabel countLabel = new JLabel ();
		
	countLabel.setText ("Now it's : " + Globals.seconds);
		
	platform.add (countLabel);
		
	TickingClock countdown = new TickingClock (countLabel);
		
	Timer timer = new Timer (5000, countdown);
		
    timer.start ();
		

	}


}