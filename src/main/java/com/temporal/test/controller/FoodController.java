package com.temporal.test.controller;

import com.temporal.test.model.FoodOrder;
import com.temporal.test.starter.FoodWorkflowStarter;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/v1/food")
public class FoodController {

  private final FoodWorkflowStarter foodWorkflowStarter;

  public FoodController(FoodWorkflowStarter foodWorkflowStarter) {
    this.foodWorkflowStarter = foodWorkflowStarter;
  }

  @PostMapping("/order")
  public String order(@RequestBody FoodOrder order) {
    foodWorkflowStarter.startWorkflow(order);
    return "FOOD ORDER";
  }
}
