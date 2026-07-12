public class GPTCloneBench  {

public static void main(String[] args)  {
	
    JFrame frame = new JFrame("Demo");
		
    frame.setLayout(new GridBagLayout());
		
    JSlider slider = new JSlider(JSlider.HORIZONTAL, 0, 50, 0);
		
    JLabel label = new JLabel("Rating");
		
    GridBagConstraints cons = new GridBagConstraints();
		
    cons.gridx = 1;
		
    cons.gridy = 1;
		
    frame.add(slider, cons);
		
    cons.gridy = 2;
		
    frame.add(label, cons);
		
    frame.setSize(300, 150);
		
    frame.setVisible(true);
		

	}


}