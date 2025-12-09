package com.example.demo.item;

import com.example.demo.category.Category;
import com.example.demo.user.User;
import jakarta.persistence.metamodel.ListAttribute;
import jakarta.persistence.metamodel.SingularAttribute;
import jakarta.persistence.metamodel.StaticMetamodel;
import javax.annotation.processing.Generated;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(Item.class)
public abstract class Item_ {

	public static volatile SingularAttribute<Item, User> createdBy;
	public static volatile SingularAttribute<Item, Double> price;
	public static volatile SingularAttribute<Item, String> name;
	public static volatile SingularAttribute<Item, String> description;
	public static volatile SingularAttribute<Item, Long> id;
	public static volatile ListAttribute<Item, Category> categories;
	public static volatile SingularAttribute<Item, Integer> stock;

	public static final String CREATED_BY = "createdBy";
	public static final String PRICE = "price";
	public static final String NAME = "name";
	public static final String DESCRIPTION = "description";
	public static final String ID = "id";
	public static final String CATEGORIES = "categories";
	public static final String STOCK = "stock";

}

