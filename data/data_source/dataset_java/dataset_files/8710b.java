public class GPTCloneBench  {

  public void processRow (ResultSet rs) throws SQLException  {
	
    long customerId = rs.getLong ("CUSTOMER_ID");
		
    Customer customer = map.get (customerId);
		
    if (customer != null)  {
		
        if (customer.getOrders () == null)  {
			
            customer.setOrders (new ArrayList < Order > ());
				
        
			}
        Order order = new Order ();
			
        order.setId (rs.getLong ("ORDER_ID"));
			
        order.setCustomerId(customerId);
			
        customer.getOrders ().add (order);
			
    
		}

	}


}