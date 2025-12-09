package com.example.demo.order;

import com.example.demo.orderitem.OrderItem;
import com.example.demo.user.User;
import jakarta.persistence.metamodel.ListAttribute;
import jakarta.persistence.metamodel.SingularAttribute;
import jakarta.persistence.metamodel.StaticMetamodel;
import java.time.Instant;
import javax.annotation.processing.Generated;

@Generated(value = "org.hibernate.jpamodelgen.JPAMetaModelEntityProcessor")
@StaticMetamodel(Order.class)
public abstract class Order_ {

	public static volatile SingularAttribute<Order, Instant> createdAt;
	public static volatile SingularAttribute<Order, Boolean> isDeleted;
	public static volatile SingularAttribute<Order, Long> id;
	public static volatile ListAttribute<Order, OrderItem> items;
	public static volatile SingularAttribute<Order, User> user;
	public static volatile SingularAttribute<Order, OrderStatus> status;

	public static final String CREATED_AT = "createdAt";
	public static final String IS_DELETED = "isDeleted";
	public static final String ID = "id";
	public static final String ITEMS = "items";
	public static final String USER = "user";
	public static final String STATUS = "status";

}

