public class GPTCloneBench  {

 public static void main (String Args[])  {
	
	JFrame window = new JFrame ();
		
	window.setDefaultCloseOperation (JFrame.HIDE_ON_CLOSE);
		
	window.setSize (1500, 1500);
		
	window.setVisible (true);
		
	JLabel countLabel = new JLabel ();
		
	countLabel.setText ("Time left: " + Globals.seconds);
		
	window.add (countLabel);
		
	CountdownCounter countdown = new CountdownCounter (countLabel);
		
	Timer timer = new Timer (5000, countdown);
		
    timer.start ();
		

	}


}