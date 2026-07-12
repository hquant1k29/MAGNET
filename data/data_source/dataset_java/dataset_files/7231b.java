public class GPTCloneBench  {

public static void main(String[] args)  {
	
    JFrame frame = new JFrame();
		
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
    frame.setSize(300, 300);
		
    JLabel label = new JLabel("Seconds left : " + Globals.seconds);
		
    frame.add(label, BorderLayout.NORTH);
		
    CountDown countDown = new CountDown(label);
		
    Timer timer = new Timer(6000, countDown);
		
    timer.start ();
		
    frame.setVisible(true);
		

	}


}