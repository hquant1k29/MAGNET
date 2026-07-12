public class GPTCloneBench  {

 public void run ()  {
	JMenuBar menuBar = new JMenuBar();
		
    JMenu mainMenu = new JMenu("A regular menu");
		
    mainMenu.add(new JMenuItem("Menu item"));
		
    mainMenu.addSeparator();
		
    JMenu gridMenu = new JMenu("Grid Menu");
		
    gridMenu.getPopupMenu().setLayout(new GridLayout(2,2));
		
    gridMenu.add(new JMenuItem("Top Left"));
		
    gridMenu.add(new JMenuItem("Top Right"));
		
    gridMenu.add(new JMenuItem("Bottom Left"));
		
    gridMenu.add(new JMenuItem("Bottom Right"));
		
    mainMenu.add(gridMenu);
		
    menuBar.add(mainMenu);
		
    JFrame frame = new JFrame("Menus");
		
    frame.setJMenuBar(menuBar);
		
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
    frame.pack();
		
    frame.setVisible(true);
		

	}


}