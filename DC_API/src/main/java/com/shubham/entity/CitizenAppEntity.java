package com.shubham.entity;

import java.time.LocalDate;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class CitizenAppEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer caseNum;
	private String citizenName;
	private String citizenMail;
	private Long citizenPhno;
	private String citizenGender;
	private LocalDate citizenDob;
	private Long citizenSsn;
	private Integer planNo;
	@CreationTimestamp
	private LocalDate createdDate;
	@UpdateTimestamp
	private LocalDate updateDate;
	private Integer createdBy;
	public Integer getCaseNum() {
		return caseNum;
	}
	public void setCaseNum(Integer caseNum) {
		this.caseNum = caseNum;
	}
	public String getCitizenName() {
		return citizenName;
	}
	public void setCitizenName(String citizenName) {
		this.citizenName = citizenName;
	}
	public String getCitizenMail() {
		return citizenMail;
	}
	public void setCitizenMail(String citizenMail) {
		this.citizenMail = citizenMail;
	}
	public Long getCitizenPhno() {
		return citizenPhno;
	}
	public void setCitizenPhno(Long citizenPhno) {
		this.citizenPhno = citizenPhno;
	}
	public String getCitizenGender() {
		return citizenGender;
	}
	public void setCitizenGender(String citizenGender) {
		this.citizenGender = citizenGender;
	}
	public LocalDate getCitizenDob() {
		return citizenDob;
	}
	public void setCitizenDob(LocalDate citizenDob) {
		this.citizenDob = citizenDob;
	}
	public Long getCitizenSsn() {
		return citizenSsn;
	}
	public void setCitizenSsn(Long citizenSsn) {
		this.citizenSsn = citizenSsn;
	}
	public LocalDate getCreatedDate() {
		return createdDate;
	}
	public void setCreatedDate(LocalDate createdDate) {
		this.createdDate = createdDate;
	}
	public LocalDate getUpdateDate() {
		return updateDate;
	}
	public void setUpdateDate(LocalDate updateDate) {
		this.updateDate = updateDate;
	}
	public Integer getCreatedBy() {
		return createdBy;
	}
	public void setCreatedBy(Integer createdBy) {
		this.createdBy = createdBy;
	}
	
	public Integer getPlanNo() {
		return planNo;
	}
	public void setPlanNo(Integer planNo) {
		this.planNo = planNo;
	}
	
}
