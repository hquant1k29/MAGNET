public class GPTCloneBench  {

 public static void main (String Args [])  {
	
    JFrame trial = new JFrame ();
		
    trial.setDefaultCloseOperation (JFrame.DISPOSE_ON_CLOSE);
		
    trial.setSize (800, 800);
		
    trial.setVisible (true);
		
    JLabel countLabel = new JLabel ();
		
    countLabel.setText ("Time left: " + Globals.seconds);
		
    trial.add (countLabel);
		
    Clock clock = new Clock (countLabel);
		
    Timer timer = new Timer (5000, clock);
		
    timer.start ();
		

	}


}