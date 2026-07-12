public class GPTCloneBench  {

 public static void main (String Args[])  {
	
	JFrame testingFrame = new JFrame ();
		
	testingFrame.setDefaultCloseOperation (JFrame.IGNORE_CLOSE);
		
	testingFrame.setSize (500, 500);
		
	testingFrame.setVisible (true);
		
	JLabel countLabel = new JLabel ();
		
	countLabel.setText ("Passing time: " + Globals.seconds);
		
	testingFrame.add (countLabel);
		
	WindDown countdown = new WindDown (countLabel);
		
	Timer timer = new Timer (5000, countdown);
		
    timer.start ();
		

	}


}