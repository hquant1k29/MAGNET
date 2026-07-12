public class GPTCloneBench  {

 private String getContactByName (Context context, String number)  {
	
    String name = null;
		
    String[] selectionArgs = new String[] {
		number
		};
    String[] projection = new String []  {
		 ContactsContract.CommonDataKinds.Phone.DISPLAY_NAME, ContactsContract.CommonDataKinds.Phone.CONTACT_ID 
		};
    Uri contactUri = Uri.withAppendedPath(ContactsContract.CommonDataKinds.Phone.CONTENT_FILTER_URI, Uri.encode(number));
		
    Cursor cursor = context.getContentResolver().query(contactUri, projection, null, selectionArgs, null);
		
    if (cursor != null)  {
		
        if (cursor.moveToFirst())  {
			
            name = cursor.getString(cursor.getColumnIndex(ContactsContract.CommonDataKinds.Phone.DISPLAY_NAME));
				
            Log.v(TAG, "Started uploadcontactphoto: Contact Found @ " + number);
				
            Log.v(TAG, "Started uploadcontactphoto: Contact name  = " + name);
				
        
			} else  {
			
            Log.v(TAG, "Contact Not Found @ " + number);
				
        
			}
        cursor.close();
			
    
		}
    return name;
		

	}


}