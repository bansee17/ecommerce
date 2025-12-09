package com.example.demo.category;

import jakarta.persistence.metamodel.ListAttribute;
import jakarta.persistence.metamodel.SingularAttribute;
import jakarta.persistence.metamodel.StaticMetamodel;
import javax.annotation.processing.Generated;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(Category.class)
public abstract class Category_ {

	public static volatile SingularAttribute<Category, Category> parent;
	public static volatile ListAttribute<Category, Category> children;
	public static volatile SingularAttribute<Category, String> name;
	public static volatile SingularAttribute<Category, Integer> id;

	public static final String PARENT = "parent";
	public static final String CHILDREN = "children";
	public static final String NAME = "name";
	public static final String ID = "id";

}

