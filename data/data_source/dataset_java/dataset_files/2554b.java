public class GPTCloneBench  {

 public void run ()  {
	JFrame frame2 = new JFrame("Frame 2");
		
    frame2.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		
    frame2.getContentPane().add(new JLabel("Hello in Frame 2"));
		
    frame2.setSize(new Dimension(200,200));
		
    frame2.setLocation(200, 200);
		
    frame2.setVisible(true);
		
    isThereReallyEDT();
		

	}


}