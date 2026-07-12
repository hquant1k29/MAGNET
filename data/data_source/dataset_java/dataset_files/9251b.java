public class GPTCloneBench  {

 protected void onActivityResult (int requestCode, int resultCode, Intent data)  {
	 
    super.onActivityResult (requestCode, resultCode, data);
		
    if (requestCode == IMAGE_CAPTURE && resultCode == Activity.RESULT_OK)  {
		
        DatabaseBuilder dbBuilder = new DatabaseBuilder(this);
			
        dbBuilder.insertData(data.getData().toString());
			
        dbBuilder.close ();
			
    
		}

	}


}