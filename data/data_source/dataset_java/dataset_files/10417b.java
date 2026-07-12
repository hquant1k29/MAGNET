public class GPTCloneBench  {

 public void processRow(ResultSet rs) throws SQLException  {
	
    map.computeIfPresent(rs.getLong("CUSTOMER_ID"), (k, v) ->  {
		
        if(v.getOrders() == null)
            v.setOrders(new ArrayList<Order>());
			
        Order order = new Order();
			
        order.setId(rs.getLong("ORDER_ID"));
			
        v.getOrders().add(order);
			
        return v;
			
    
		});
		

	}


}