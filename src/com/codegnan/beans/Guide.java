package com.codegnan.beans;

public class Guide {
	private int id;
	private String name;
	private String language;
	private int experience;

	public Guide(int id, String name, String language, int experience) {
		super();
		this.id = id;
		this.name = name;
		this.language = language;
		this.experience = experience;
	}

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

	public String getLanguage() {
		return language;
	}

	public void setLanguage(String language) {
		this.language = language;
	}

	public int getExperience() {
		return experience;
	}

	public void setExperience(int experience) {
		this.experience = experience;
	}

	@Override
	public String toString() {
		return "Guide [id=" + id + ", name=" + name + ", language=" + language + ", experience=" + experience + "]";
	}
}
