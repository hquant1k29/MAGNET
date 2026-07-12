public class GPTCloneBench  {

public void actionPerformed (ActionEvent e)  {
	
    long start = System.currentTimeMillis();
		
    frame.getContentPane().removeAll ();
		
    long end = System.currentTimeMillis();
		
    JPanel newPanel = new JPanel ();
		
    newPanel.setBackground (Color.ORANGE);
		
    frame.add (newPanel, BorderLayout.NORTH);
		
    frame.repaint();
		

	}


}