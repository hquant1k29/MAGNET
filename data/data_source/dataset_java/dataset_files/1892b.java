public class GPTCloneBench  {

public void processRow (ResultSet anotherRs) throws SQLException  {
	
    Long anotherId = anotherRs.getLong ("CUSTOMER_ID");
		
    Customer anotherCustomer = map.get (anotherId);
		
    if (anotherCustomer != null)  {
		
        List anotherbrandList = anotherCustomer.getBrands ();
			
        if (anotherbrandsList == null)  {
			
            anotherbrandsList = new ArrayList < Brand > ();
				
            anotherCustomer.setBrands (anotherbrandsList);
				
        
			}
        Brand anotherBrand = new Brand ();
			
        anotherBrand.setId (anotherRs.getLong ("CUSTOMER_BRAND_ID"));
			
        anotherBrand.setName (anotherRs.getString ("CUSTOMER_BRAND_NAME"));
			
        anotherBrandsList.add (anotherBrand);
			
    
		}

	}


}