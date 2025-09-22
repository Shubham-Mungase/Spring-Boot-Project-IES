package com.shubham.response;

public class DashBoradResponse {
	
	
	private Integer plansCount;
	private Long citizensAproverdCnt;
	private Long citizensDeniedCnt;
	private Long benefitAmtTotal;
	
	
	
	
	public Integer getPlansCount() {
		return plansCount;
	}
	public void setPlansCount(Integer plansCount) {
		this.plansCount = plansCount;
	}
	public Long getCitizensAproverdCnt() {
		return citizensAproverdCnt;
	}
	public void setCitizensAproverdCnt(Long citizensAproverdCnt) {
		this.citizensAproverdCnt = citizensAproverdCnt;
	}
	public Long getCitizensDeniedCnt() {
		return citizensDeniedCnt;
	}
	public void setCitizensDeniedCnt(Long citizensDeniedCnt) {
		this.citizensDeniedCnt = citizensDeniedCnt;
	}
	public Long getBenefitAmtTotal() {
		return benefitAmtTotal;
	}
	public void setBenefitAmtTotal(Long benefitAmtTotal) {
		this.benefitAmtTotal = benefitAmtTotal;
	}

}
