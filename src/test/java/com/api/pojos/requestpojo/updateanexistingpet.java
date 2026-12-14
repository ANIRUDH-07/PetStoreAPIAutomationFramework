package com.api.pojos.requestpojo;

import java.util.Arrays;

public class updateanexistingpet {

	private long id;
	private Category category;
	private String name;
	private String[] photoUrls;
	private Tags[] tags;
	private String status;

	public updateanexistingpet() {
	}

	private updateanexistingpet(long id, Category category, String name, String[] photoUrls, Tags[] tags,
			String status) {
		super();
		this.id = id;
		this.category = category;
		this.name = name;
		this.photoUrls = photoUrls;
		this.tags = tags;
		this.status = status;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public Category getCategory() {
		return category;
	}

	public void setCategory(Category category) {
		this.category = category;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String[] getPhotoUrls() {
		return photoUrls;
	}

	public void setPhotoUrls(String[] photoUrls) {
		this.photoUrls = photoUrls;
	}

	public Tags[] getTags() {
		return tags;
	}

	public void setTags(Tags[] tags) {
		this.tags = tags;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	@Override
	public String toString() {
		return "updateanexistingpet [id=" + id + ", category=" + category + ", name=" + name + ", photoUrls="
				+ Arrays.toString(photoUrls) + ", tags=" + Arrays.toString(tags) + ", status=" + status + "]";
	}

	// Implementing builder design pattern
	public static class Builder {
		private long id;
		private Category category;
		private String name;
		private String[] photoUrls;
		private Tags[] tags;
		private String status;

		public Builder id(long id) {
			this.id = id;
			return this;
		}

		public Builder category(Category category) {
			this.category = category;
			return this;
		}

		public Builder name(String name) {
			this.name = name;
			return this;
		}

		public Builder photoUrls(String[] photoUrls) {
			this.photoUrls = photoUrls;
			return this;
		}

		public Builder Tags(Tags[] tags) {
			this.tags = tags;
			return this;
		}

		public Builder status(String status) {
			this.status = status;
			return this;
		}

		public updateanexistingpet build() {
			updateanexistingpet UpdateAnExistingPet = new updateanexistingpet(id, category, name, photoUrls, tags,
					status);
			return UpdateAnExistingPet;
		}
	}

}
