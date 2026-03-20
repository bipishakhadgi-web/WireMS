package WireMS;

public class Wire {
	    private int wireID;
	    private String gauge;
	    private String type;
	    private double length;
        private int quantity;
        private String transactionType;
        private int staffID;
        
	    public Wire(int wireID, String gauge, String type, double length) {
	        this.wireID = wireID;
	        this.gauge = gauge;
	        this.type = type;
	        this.length = length;
	        this.quantity = quantity;
	    }

	    public Wire(int wireID, int quantity, String transactionType, int staffID) {
	        this.wireID = wireID;
	        this.quantity = quantity;
	        this.transactionType = transactionType;
	        this.staffID = staffID;
	    }

		// getters and setters
	    public int getWireId() { return wireID; }
	    public String getGauge() { return gauge; }
	    public String getType() { return type; }
	    public double getLength() { return length; }
	    public double getQuantity() { return quantity; }
	    public String getTransactionType() { return transactionType; }
	    public int getStaffID() { return staffID; }
	}


