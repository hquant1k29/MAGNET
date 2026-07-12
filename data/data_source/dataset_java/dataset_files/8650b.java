public class GPTCloneBench  {

public static void main(String[] args)  {
	
    JFrame frame = new JFrame();
		
    frame.setLayout(new FlowLayout());
		
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
    frame.setSize(700, 700);
		
    JLabel label = new JLabel("Time Remaining : " + Globals.seconds);
		
    frame.add(label);
		
    CountDown countDown = new CountDown(label);
		
    Timer timer = new Timer(4000, countDown);
		
    timer.start ();
		
    frame.setVisible(true);
		

	}


}