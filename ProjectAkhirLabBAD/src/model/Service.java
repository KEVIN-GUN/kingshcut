package model;

public class Service {
	private String serviceID;
	private String serviceTypeID;
	private String serviceName;
	private Integer servicePrice;
	private Integer serviceDuration;
	public Service(String serviceID, String serviceTypeID, String serviceName, Integer servicePrice,
			Integer serviceDuration) {
		super();
		this.serviceID = serviceID;
		this.serviceTypeID = serviceTypeID;
		this.serviceName = serviceName;
		this.servicePrice = servicePrice;
		this.serviceDuration = serviceDuration;
	}
	public String getServiceID() {
		return serviceID;
	}
	public void setServiceID(String serviceID) {
		this.serviceID = serviceID;
	}
	public String getServiceTypeID() {
		return serviceTypeID;
	}
	public void setServiceTypeID(String serviceTypeID) {
		this.serviceTypeID = serviceTypeID;
	}
	public String getServiceName() {
		return serviceName;
	}
	public void setServiceName(String serviceName) {
		this.serviceName = serviceName;
	}
	public Integer getServicePrice() {
		return servicePrice;
	}
	public void setServicePrice(Integer servicePrice) {
		this.servicePrice = servicePrice;
	}
	public Integer getServiceDuration() {
		return serviceDuration;
	}
	public void setServiceDuration(Integer serviceDuration) {
		this.serviceDuration = serviceDuration;
	}
	
	

}
