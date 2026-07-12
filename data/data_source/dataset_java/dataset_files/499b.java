public class GPTCloneBench  {

 public static void main (String Args[])  {
	
	JFrame frame = new JFrame ();
		
	frame.setDefaultCloseOperation (JFrame.EXIT_ON_CLOSE);
		
	frame.setSize (600, 600);
		
	frame.setVisible (true);
		
	JLabel label = new JLabel ();
		
	label.setText ("Time remaining: " + Globals.seconds);
		
	frame.add (label);
		
	CountdownTimer countdown = new CountdownTimer (label);
		
	Timer timer = new Timer (5000, countdown);
		
    timer.start ();
		

	}


}