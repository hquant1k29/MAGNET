public class GPTCloneBench  {

@Override
public void onActivityResult(int requestCode, int resultCode, Intent data)  {
	
    super.onActivityResult(requestCode, resultCode, data);
		
    if (requestCode == TEXT_REQUEST && resultCode == RESULT_OK)  {
		
        DBHelper helper = new DBHelper(this);
			
        SQLiteDatabase db = helper.getWritableDatabase();
			
        db.execSQL("INSERT INTO notes VALUES ('"+text+"')");
			
        db.close();
			
        helper.close();
			
    
		}

	}


}