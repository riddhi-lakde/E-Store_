package com.estore.entity;

import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "category")
public class Category {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "category_id")
    private Long categoryId;

    @NotNull
    @Size(max = 50)
    @Column(name = "category_name")
    private String categoryName;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "parent_category_id")
    private Category parentCategory;

    @Column(name = "category_level")
    private int level;

    // Default Constructor
    public Category() {

    }

    // Parameterized Constructor
    public Category(Long categoryId, String categoryName, Category parentCategory, int level) {
        super();
        this.categoryId = categoryId;
        this.categoryName = categoryName;
        this.parentCategory = parentCategory;
        this.level = level;
    }

    // Getters and Setters

<<<<<<< HEAD
    public Long getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(Long categoryId) {
        this.categoryId = categoryId;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    public Category getParentCategory() {
        return parentCategory;
    }

    public void setParentCategory(Category parentCategory) {
        this.parentCategory = parentCategory;
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    @Override
    public int hashCode() {
        return Objects.hash(categoryId, categoryName, parentCategory, level);
    }

    @Override
    public boolean equals(Object obj) {

        if (this == obj)
            return true;

        if (obj == null)
            return false;

        if (getClass() != obj.getClass())
            return false;

        Category other = (Category) obj;

        return Objects.equals(categoryId, other.categoryId)
                && Objects.equals(categoryName, other.categoryName)
                && Objects.equals(parentCategory, other.parentCategory)
                && level == other.level;
    }

    @Override
    public String toString() {
        return "Category [categoryId=" + categoryId
                + ", categoryName=" + categoryName
                + ", parentCategory=" + parentCategory
                + ", level=" + level + "]";
    }

}
=======
	public void setLevel(int level) {
		this.level = level;
	}
	
}	
	
<<<<<<< HEAD
	

=======
}
>>>>>>> branch 'common_branch' of https://github.com/riddhi-lakde/E-Store_.git
>>>>>>> branch 'common_branch' of https://github.com/riddhi-lakde/E-Store_.git
