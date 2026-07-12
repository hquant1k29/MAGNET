public class GPTCloneBench  {

public static void main(String[] args)  {
	
    JFrame frame = new JFrame();
		
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
    frame.setSize(800, 800);
		
    JTextArea textArea = new JTextArea();
		
    textArea.setText("Seconds : " + Globals.seconds);
		
    frame.add(textArea, BorderLayout.CENTER);
		
    CountDown countDown = new CountDown(textArea);
		
    Timer timer = new Timer(2000, countDown);
		
    timer.start ();
		
    frame.setVisible(true);
		

	}


}