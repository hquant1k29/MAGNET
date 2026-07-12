public class GPTCloneBench  {

 public void run ()  {
	JFrame frame2 = new JFrame("Frame 2");
		
    frame2.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		
    frame2.add(new JLabel("Hello in Frame 2"));
		
    frame2.setSize(200,200);
		
    frame2.setLocationRelativeTo(null);
		
    frame2.setVisible(true);
		
    isThereReallyEDT();
		

	}


}