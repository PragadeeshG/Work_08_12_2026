package com.test1;

public class ResourceWorkOrderExtentionApproval {
	private long workOrderExtentionApproval;
	private long workOrderExtentionRequestId;
	private long workOrderId;
	private long resourceId;
	private long projectId;
	private String approvalWorkflowId;
	private String approvalLevel;
	private String approvalType;
	private String assignedApprover;
	private String approverRole;
	private String departmentName;
	private String resourceManagerApprovalSatus;
	private String projectManagerApprovalStatus;
	private String financeApprovalStatus;
	private String procurementApprovalStatus;
	private String budgetValidationStatus;
	private String contractComplianceStatus;
	private String approvedExtentionCost;

	public ResourceWorkOrderExtentionApproval() {

	}

	public ResourceWorkOrderExtentionApproval(long workOrderExtentionApproval, long workOrderExtentionRequestId,
			long workOrderId, long resourceId, long projectId, String approvalWorkflowId, String approvalLevel,
			String approvalType, String assignedApprover, String approverRole, String departmentName,
			String resourceManagerApprovalSatus, String projectManagerApprovalStatus, String financeApprovalStatus,
			String procurementApprovalStatus, String budgetValidationStatus, String contractComplianceStatus,
			String approvedExtentionCost) {
		super();
		this.workOrderExtentionApproval = workOrderExtentionApproval;
		this.workOrderExtentionRequestId = workOrderExtentionRequestId;
		this.workOrderId = workOrderId;
		this.resourceId = resourceId;
		this.projectId = projectId;
		this.approvalWorkflowId = approvalWorkflowId;
		this.approvalLevel = approvalLevel;
		this.approvalType = approvalType;
		this.assignedApprover = assignedApprover;
		this.approverRole = approverRole;
		this.departmentName = departmentName;
		this.resourceManagerApprovalSatus = resourceManagerApprovalSatus;
		this.projectManagerApprovalStatus = projectManagerApprovalStatus;
		this.financeApprovalStatus = financeApprovalStatus;
		this.procurementApprovalStatus = procurementApprovalStatus;
		this.budgetValidationStatus = budgetValidationStatus;
		this.contractComplianceStatus = contractComplianceStatus;
		this.approvedExtentionCost = approvedExtentionCost;
	}

	public long getWorkOrderExtentionApproval() {
		return workOrderExtentionApproval;
	}

	public void setWorkOrderExtentionApproval(long workOrderExtentionApproval) {
		this.workOrderExtentionApproval = workOrderExtentionApproval;
	}

	public long getWorkOrderExtentionRequestId() {
		return workOrderExtentionRequestId;
	}

	public void setWorkOrderExtentionRequestId(long workOrderExtentionRequestId) {
		this.workOrderExtentionRequestId = workOrderExtentionRequestId;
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

	public long getProjectId() {
		return projectId;
	}

	public void setProjectId(long projectId) {
		this.projectId = projectId;
	}

	public String getApprovalWorkflowId() {
		return approvalWorkflowId;
	}

	public void setApprovalWorkflowId(String approvalWorkflowId) {
		this.approvalWorkflowId = approvalWorkflowId;
	}

	public String getApprovalLevel() {
		return approvalLevel;
	}

	public void setApprovalLevel(String approvalLevel) {
		this.approvalLevel = approvalLevel;
	}

	public String getApprovalType() {
		return approvalType;
	}

	public void setApprovalType(String approvalType) {
		this.approvalType = approvalType;
	}

	public String getAssignedApprover() {
		return assignedApprover;
	}

	public void setAssignedApprover(String assignedApprover) {
		this.assignedApprover = assignedApprover;
	}

	public String getApproverRole() {
		return approverRole;
	}

	public void setApproverRole(String approverRole) {
		this.approverRole = approverRole;
	}

	public String getDepartmentName() {
		return departmentName;
	}

	public void setDepartmentName(String departmentName) {
		this.departmentName = departmentName;
	}

	public String getResourceManagerApprovalSatus() {
		return resourceManagerApprovalSatus;
	}

	public void setResourceManagerApprovalSatus(String resourceManagerApprovalSatus) {
		this.resourceManagerApprovalSatus = resourceManagerApprovalSatus;
	}

	public String getProjectManagerApprovalStatus() {
		return projectManagerApprovalStatus;
	}

	public void setProjectManagerApprovalStatus(String projectManagerApprovalStatus) {
		this.projectManagerApprovalStatus = projectManagerApprovalStatus;
	}

	public String getFinanceApprovalStatus() {
		return financeApprovalStatus;
	}

	public void setFinanceApprovalStatus(String financeApprovalStatus) {
		this.financeApprovalStatus = financeApprovalStatus;
	}

	public String getProcurementApprovalStatus() {
		return procurementApprovalStatus;
	}

	public void setProcurementApprovalStatus(String procurementApprovalStatus) {
		this.procurementApprovalStatus = procurementApprovalStatus;
	}

	public String getBudgetValidationStatus() {
		return budgetValidationStatus;
	}

	public void setBudgetValidationStatus(String budgetValidationStatus) {
		this.budgetValidationStatus = budgetValidationStatus;
	}

	public String getContractComplianceStatus() {
		return contractComplianceStatus;
	}

	public void setContractComplianceStatus(String contractComplianceStatus) {
		this.contractComplianceStatus = contractComplianceStatus;
	}

	public String getApprovedExtentionCost() {
		return approvedExtentionCost;
	}

	public void setApprovedExtentionCost(String approvedExtentionCost) {
		this.approvedExtentionCost = approvedExtentionCost;
	}

}
