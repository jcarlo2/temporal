package com.temporal.test.activity.impl;

import com.temporal.test.activity.FoodActivity;
import com.temporal.test.model.FoodOrder;
import org.springframework.stereotype.Service;

@Service
public class FoodActivityImpl implements FoodActivity {

  @Override
  public boolean order(FoodOrder order) {
    // implement order logic
    return false;
  }
}
