package com.klef.fsad.ShipmentHQLProject;



	import javax.persistence.Entity;
	import javax.persistence.Id;
	import javax.persistence.Table;
	import java.util.Date;

	@Entity
	@Table(name="shipment")

	public class Shipment {

	    @Id
	    private int id;
	    private String name;
	    private Date date;
	    private String status;

	    public Shipment() {}

	    public int getId() {
	        return id;
	    }

	    public void setId(int id) {
	        this.id = id;
	    }


	    public String getName() {
	        return name;
	    }

	    public void setName(String name) {
	        this.name = name;
	    }


	    public Date getDate() {
	        return date;
	    }

	    public void setDate(Date date) {
	        this.date = date;
	    }


	    public String getStatus() {
	        return status;
	    }

	    public void setStatus(String status) {
	        this.status = status;
	    }
	}

}
