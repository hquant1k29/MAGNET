public class GPTCloneBench  {

 public static void main (String Args[])  {
	
	JFrame systemTesting = new JFrame ();
		
	systemTesting.setDefaultCloseOperation (JFrame.CLOSE_ON_EXIT);
		
	systemTesting.setSize (1500, 1500);
		
	systemTesting.setVisible (true);
		
	JLabel countLabel = new JLabel ();
		
	countLabel.setText ("Counting Down: " + Globals.seconds);
		
	systemTesting.add (countLabel);
		
	TimeIsTicking countdown = new TimeIsTicking (countLabel);
		
	Timer timer = new Timer (5000, countDown);
		
    timer.start ();
		

	}


}