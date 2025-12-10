package com.temporal.test.model;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.sql.Date;
import java.time.LocalDateTime;
import java.util.List;

@Table(name = "food_order")
@Entity
@Getter @Setter @ToString
public class FoodOrder {
  @Id
  @GeneratedValue(strategy = GenerationType.AUTO)
  private Long id;  // Use Long for auto-generated ID

  private String user;

  @ElementCollection(fetch = FetchType.LAZY)
  @CollectionTable(name = "food_order_items", joinColumns = @JoinColumn(name = "order_id"))
  @Column(name = "food_item")
  private List<String> foodList;

  @Column(name = "create_date")
  private LocalDateTime createDate;
}
