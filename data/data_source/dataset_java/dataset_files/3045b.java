public class GPTCloneBench  {

protected void onActivityResult (int requestCode, int resultCode, Intent data)  {
	
    super.onActivityResult (requestCode, resultCode, data);
		
    if (requestCode == IMAGE_CAPTURE && resultCode == Activity.RESULT_OK)  {
		
        OracleHelper dbHelper = new OracleHelper (this);
			
        Statement sql = dbHelper.getWritableStatement ();
			
        sql.executeUpdate ("insert statement for inserting path to database");
			
        sql.close ();
			
        dbHelper.close ();
			
    
		}

	}


}