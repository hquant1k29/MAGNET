public class MainNine  {

    public static void main(String[] args)  {
	
        JFrame frame = new JFrame ("Video Player");
		
        JPanel iconPanel = new JPanel ();
		
        JPanel grid = new JPanel (new FlowLayout (FlowLayout.CENTER));
		
        JButton playButton = new JButton ("Play");
		
        JButton pauseButton = new JButton ("Pause");
		
        JButton stopButton = new JButton ("Stop");
		
        frame.getContentPane().add (iconPanel);
		
        iconPanel.add (playButton);
		
        iconPanel.add (pauseButton);
		
        iconPanel.add (stopButton);
		
        grid.setBackground (Color.BLACK);
		
        frame.setLayout (new GridLayout (2, 1));
		
        frame.getContentPane().add (grid);
		
        frame.getContentPane().add (iconPanel);
		
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
        frame.pack ();
		
        frame.setLocationRelativeTo (null);
		
        frame.setVisible(true);
		
    
	}

}
