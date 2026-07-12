public class GPTCloneBench  {

 public void run ()  {
	JFrame frame2 = new JFrame("Frame 2");
		
    frame2.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
		
    frame2.setContentPane(new JPanel(new FlowLayout()));
		
    frame2.getContentPane().add(new JLabel("Hello in Frame 2"));
		
    frame2.setBounds(200, 200, 200, 200);
		
    frame2.setVisible(true);
		
    isThereReallyEDT();
		

	}


}