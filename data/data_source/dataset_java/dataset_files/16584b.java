public class GPTCloneBench  {

 public void processRow (ResultSet rs) throws SQLException  {
	
    Long id = rs.getLong ("CUSTOMER_ID");
		
    Customer customer = map.get (id);
		
    if (customer != null)  {
		
        if (customer.getOrders () == null)  {
			
            customer.setOrders (new ArrayList < Order > ());
				
        
			}
        long orderId = rs.getLong ("ORDER_ID");
			
        Order order = new Order (orderId, id);
			
        customer.getOrders().add(order);
			
    
		}

	}


}