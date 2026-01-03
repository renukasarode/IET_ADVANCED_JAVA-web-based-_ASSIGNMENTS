package com.demo.beans;

public class Skill {
	
	private int skillId;
	private String skillName;
	private int experience;
	
	public Skill() {
		super();
	}

	public Skill(int skillId, String skillName, int experience) {
		super();
		this.skillId = skillId;
		this.skillName = skillName;
		this.experience = experience;
	}

	public int getSkillId() {
		return skillId;
	}

	public void setSkillId(int skillId) {
		this.skillId = skillId;
	}

	public String getSkillName() {
		return skillName;
	}

	public void setSkillName(String skillName) {
		this.skillName = skillName;
	}

	public int getExperience() {
		return experience;
	}

	public void setExperience(int experience) {
		this.experience = experience;
	}

	@Override
	public String toString() {
		return "Skill [skillId=" + skillId + ", skillName=" + skillName + ", experience=" + experience + "]";
	}
}
