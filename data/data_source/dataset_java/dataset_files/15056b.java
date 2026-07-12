public class GPTCloneBench  {

private String retrieveContactName(Context context, String phoneNumber)  {
	
    String contactName = null;
		
    Cursor cursor = context.getContentResolver().query(Uri.withAppendedPath(ContactsContract.PhoneLookup.CONTENT_FILTER_URI, Uri.encode(phoneNumber)), new String[] {
		ContactsContract.PhoneLookup.DISPLAY_NAME
		}, null, null, null);
		
    if(cursor != null)  {
		
        if (cursor.moveToFirst())  {
			
            contactName = cursor.getString(0);
				
        
			}
        cursor.close();
			
    
		}
    return contactName;
		

	}


}