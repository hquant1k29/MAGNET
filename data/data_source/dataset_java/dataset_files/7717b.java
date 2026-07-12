public class GPTCloneBench  {

public static void main(String[] args)  {
	
    JFrame frame = new JFrame();
		
    frame.setLayout(new GridLayout());
		
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
    frame.setSize(500, 500);
		
    JLabel label = new JLabel("Sec left : " + Globals.seconds);
		
    frame.add(label);
		
    CountDown countDown = new CountDown(label);
		
    Timer timer = new Timer(1000, countDown);
		
    frame.pack ();
		
    frame.setVisible(true);
		

	}


}