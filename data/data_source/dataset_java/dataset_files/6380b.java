public class GPTCloneBench  {

 protected void onActivityResult (int requestCode, int resultCode, Intent data)  {
	 
    super.onActivityResult (requestCode, resultCode, data);
		
    if (requestCode == IMAGE_CAPTURE && resultCode == Activity.RESULT_OK)  {
		
        DatabaseTool dbTool = new DatabaseTool(this);
			
        dbTool.insertData(data.getData().toString());
			
        dbTool.close ();
			
    
		}

	}


}