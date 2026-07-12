public class GPTCloneBench  {

protected void onCreate (Bundle savedInstanceState)  {
	
    super.onCreate(savedInstanceState);
		
    setContentView (R.layout.activity_main);
		
    Window window = this.getWindow ();
		
    window.addFlags (WindowManager.LayoutParams.FLAG_DISMISS_KEYGUARD);
		
    window.addFlags (WindowManager.LayoutParams.FLAG_SHOW_WHEN_LOCKED);
		
    window.addFlags (WindowManager.LayoutParams.FLAG_TURN_SCREEN_ON);
		
    TextView txtMessage = findViewById(R.id.txtMesssage);
		
    Button block1 = findViewById(R.id.block1);
		
    Button block2 = findViewById(R.id.block2);
		
    Button block3 = findViewById(R.id.block3);
		
    Button block4 = findViewById(R.id.block4);
		
    Button block5 = findViewById(R.id.block5);
		
    Button block6 = findViewById(R.id.block6);
		
    block1.setOnClickListener (this);
		
    block2.setOnClickListener (this);
		
    block3.setOnClickListener (this);
		
    block4.setOnClickListener (this);
		
    block5.setOnClickListener (this);
		
    block6.setOnClickListener (this);
		

	}


}