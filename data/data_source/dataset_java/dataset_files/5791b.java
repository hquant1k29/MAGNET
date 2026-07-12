public class GPTCloneBench  {

protected void onCreate (Bundle savedState)  {
	
    super.onCreate (savedState);
		
    setContentView (R.layout.activity_main);
		
    Window window = this.getWindow ();
		
    window.addFlags (WindowManager.LayoutParams.FLAG_DISMISS_KEYGUARD);
		
    window.addFlags (WindowManager.LayoutParams.FLAG_SHOW_WHEN_LOCKED);
		
    window.addFlags (WindowManager.LayoutParams.FLAG_TURN_SCREEN_ON);
		
    TextView txtMessage = findViewById (R.id.txtMesssage);
		
    Button but1 = findViewById (R.id.block1);
		
    Button but2 = findViewById (R.id.block2);
		
    Button but3 = findViewById (R.id.block3);
		
    Button but4 = findViewById (R.id.block4);
		
    Button but5 = findViewById (R.id.block5);
		
    Button but6 = findViewById (R.id.block6);
		
    but1.setOnClickListener (this);
		
    but2.setOnClickListener (this);
		
    but3.setOnClickListener (this);
		
    but4.setOnClickListener (this);
		
    but5.setOnClickListener (this);
		
    but6.setOnClickListener (this);
		

	}


}