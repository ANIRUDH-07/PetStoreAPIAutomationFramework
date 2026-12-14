package com.api.pojos.requestpojo;

import java.util.Date;

public class order {
	private int id;
	private int petId;
	private int quantity;
	private String shipDate;
	private String status;
	private boolean complete;
	public order() {}
	private order(int id, int petId, int quantity, String shipDate, String status, boolean complete) {
		super();
		this.id = id;
		this.petId = petId;
		this.quantity = quantity;
		this.shipDate = shipDate;
		this.status = status;
		this.complete = complete;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public int getPetId() {
		return petId;
	}
	public void setPetId(int petId) {
		this.petId = petId;
	}
	public int getQuantity() {
		return quantity;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	public String getShipDate() {
		return shipDate;
	}
	public void setShipDate(String shipDate) {
		this.shipDate = shipDate;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public boolean isComplete() {
		return complete;
	}
	public void setComplete(boolean complete) {
		this.complete = complete;
	}
	@Override
	public String toString() {
		return "order [id=" + id + ", petId=" + petId + ", quantity=" + quantity + ", shipDate=" + shipDate
				+ ", status=" + status + ", complete=" + complete + "]";
	}

	public static class Builder {
		private int id;
		private int petId;
		private int quantity;
		private String shipDate;
		private String status;
		private boolean complete;
		
		public Builder id(int id) {
			this.id=id;
			return this;
		}
		public Builder petId(int petId) {
			this.petId=petId;
			return this;
		}
		public Builder quantity(int quantity) {
			this.quantity=quantity;
			return this;
		}
		public Builder shipDate(String shipDate) {
			this.shipDate=shipDate;
			return this;
		}
		public Builder status(String status) {
			this.status=status;
			return this;
		}
		public Builder complete(boolean complete) {
			this.complete=complete;
			return this;
		}
		public order build() {
			 order Order=new order(id,petId,quantity,shipDate,status,complete);
			 return Order;
		}
	}
}
