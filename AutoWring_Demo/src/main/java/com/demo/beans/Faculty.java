package com.demo.beans;

public class Faculty {
	
	private int fid;
	private String fName;
	private Skill SpecSkill;
	private Address add;
	
	public Faculty() {
		super();
	}
	public Faculty(int fid, String fName, Skill specSkill, Address add) {
		super();
		this.fid = fid;
		this.fName = fName;
		SpecSkill = specSkill;
		this.add = add;
	}
	public int getFid() {
		return fid;
	}
	public void setFid(int fid) {
		this.fid = fid;
	}
	public String getfName() {
		return fName;
	}
	public void setfName(String fName) {
		this.fName = fName;
	}
	public Skill getSpecSkill() {
		return SpecSkill;
	}
	public void setSpecSkill(Skill specSkill) {
		SpecSkill = specSkill;
	}
	public Address getAdd() {
		return add;
	}
	public void setAdd(Address add) {
		this.add = add;
	}
	@Override
	public String toString() {
		return "Faculty [fid=" + fid + ", fName=" + fName + ", add=" + add + "]";
	}
}
