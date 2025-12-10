package com.temporal.test.activity;

import com.temporal.test.model.FoodOrder;
import io.temporal.activity.ActivityInterface;

@ActivityInterface
public interface FoodActivity {
  boolean order(FoodOrder order);
}
