package com.test1;

public class ResourceWorkOrderExtentionRequest {
	private long workOrderExtentionResquestId;
	private long workOrderId;
	private long resourceId;
	private String resourceName;
	private String resourceType;
	private long projectId;
	private String projectName;
	private String businessUnit;
	private String vendorId;
	private String vendorName;
	private String originalWorkOrderStartDate;
	private String originalWorkOrderEndDate;
	private String proposedExtentionStartDate;
	private String proposedextentionEndDate;
	private long extentionDuration;
	private String extentionReason;
	private String extentionJustification;
	private String resourceAvailabilityStatus;

	public ResourceWorkOrderExtentionRequest() {

	}

	public ResourceWorkOrderExtentionRequest(long workOrderExtentionResquestId, long workOrderId, long resourceId,
			String resourceName, String resourceType, long projectId, String projectName, String businessUnit,
			String vendorId, String vendorName, String originalWorkOrderStartDate, String originalWorkOrderEndDate,
			String proposedExtentionStartDate, String proposedextentionEndDate, long extentionDuration,
			String extentionReason, String extentionJustification, String resourceAvailabilityStatus) {
		super();
		this.workOrderExtentionResquestId = workOrderExtentionResquestId;
		this.workOrderId = workOrderId;
		this.resourceId = resourceId;
		this.resourceName = resourceName;
		this.resourceType = resourceType;
		this.projectId = projectId;
		this.projectName = projectName;
		this.businessUnit = businessUnit;
		this.vendorId = vendorId;
		this.vendorName = vendorName;
		this.originalWorkOrderStartDate = originalWorkOrderStartDate;
		this.originalWorkOrderEndDate = originalWorkOrderEndDate;
		this.proposedExtentionStartDate = proposedExtentionStartDate;
		this.proposedextentionEndDate = proposedextentionEndDate;
		this.extentionDuration = extentionDuration;
		this.extentionReason = extentionReason;
		this.extentionJustification = extentionJustification;
		this.resourceAvailabilityStatus = resourceAvailabilityStatus;
	}

	public long getWorkOrderExtentionResquestId() {
		return workOrderExtentionResquestId;
	}

	public void setWorkOrderExtentionResquestId(long workOrderExtentionResquestId) {
		this.workOrderExtentionResquestId = workOrderExtentionResquestId;
	}

	public long getWorkOrderId() {
		return workOrderId;
	}

	public void setWorkOrderId(long workOrderId) {
		this.workOrderId = workOrderId;
	}

	public long getResourceId() {
		return resourceId;
	}

	public void setResourceId(long resourceId) {
		this.resourceId = resourceId;
	}

	public String getResourceName() {
		return resourceName;
	}

	public void setResourceName(String resourceName) {
		this.resourceName = resourceName;
	}

	public String getResourceType() {
		return resourceType;
	}

	public void setResourceType(String resourceType) {
		this.resourceType = resourceType;
	}

	public long getProjectId() {
		return projectId;
	}

	public void setProjectId(long projectId) {
		this.projectId = projectId;
	}

	public String getProjectName() {
		return projectName;
	}

	public void setProjectName(String projectName) {
		this.projectName = projectName;
	}

	public String getBusinessUnit() {
		return businessUnit;
	}

	public void setBusinessUnit(String businessUnit) {
		this.businessUnit = businessUnit;
	}

	public String getVendorId() {
		return vendorId;
	}

	public void setVendorId(String vendorId) {
		this.vendorId = vendorId;
	}

	public String getVendorName() {
		return vendorName;
	}

	public void setVendorName(String vendorName) {
		this.vendorName = vendorName;
	}

	public String getOriginalWorkOrderStartDate() {
		return originalWorkOrderStartDate;
	}

	public void setOriginalWorkOrderStartDate(String originalWorkOrderStartDate) {
		this.originalWorkOrderStartDate = originalWorkOrderStartDate;
	}

	public String getOriginalWorkOrderEndDate() {
		return originalWorkOrderEndDate;
	}

	public void setOriginalWorkOrderEndDate(String originalWorkOrderEndDate) {
		this.originalWorkOrderEndDate = originalWorkOrderEndDate;
	}

	public String getProposedExtentionStartDate() {
		return proposedExtentionStartDate;
	}

	public void setProposedExtentionStartDate(String proposedExtentionStartDate) {
		this.proposedExtentionStartDate = proposedExtentionStartDate;
	}

	public String getProposedextentionEndDate() {
		return proposedextentionEndDate;
	}

	public void setProposedextentionEndDate(String proposedextentionEndDate) {
		this.proposedextentionEndDate = proposedextentionEndDate;
	}

	public long getExtentionDuration() {
		return extentionDuration;
	}

	public void setExtentionDuration(long extentionDuration) {
		this.extentionDuration = extentionDuration;
	}

	public String getExtentionReason() {
		return extentionReason;
	}

	public void setExtentionReason(String extentionReason) {
		this.extentionReason = extentionReason;
	}

	public String getExtentionJustification() {
		return extentionJustification;
	}

	public void setExtentionJustification(String extentionJustification) {
		this.extentionJustification = extentionJustification;
	}

	public String getResourceAvailabilityStatus() {
		return resourceAvailabilityStatus;
	}

	public void setResourceAvailabilityStatus(String resourceAvailabilityStatus) {
		this.resourceAvailabilityStatus = resourceAvailabilityStatus;
	}

}
