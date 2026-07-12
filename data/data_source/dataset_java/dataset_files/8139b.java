public class GPTCloneBench  {

  public void processRow (ResultSet rs) throws SQLException  {
	
    Long id = rs.getLong ("CUSTOMER_ID");
		
    Customer customer = map.get (id);
		
    if (customer != null)  {
		
        if (customer.getOrders () == null)  {
			
            customer.setOrders (new ArrayList < Order > ());
				
        
			}
        Order order = new Order ();
			
        order.setCustomerId (id);
			
        order.setId (rs.getLong ("ORDER_ID"));
			
    customer.getOrders ().add (order);
			
    
		}

	}


}