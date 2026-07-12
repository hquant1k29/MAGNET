public class GPTCloneBench  {

 public void processRow(ResultSet rs) throws SQLException  {
	
    if(map.containsKey(rs.getLong("CUSTOMER_ID")))  {
		
        Order order = new Order();
			
        order.setId(rs.getLong("ORDER_ID"));
			
        map.get(rs.getLong("CUSTOMER_ID")).getOrders().add(order);
			
    
		}

	}


}