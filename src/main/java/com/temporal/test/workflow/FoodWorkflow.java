package com.temporal.test.workflow;

import com.temporal.test.model.FoodOrder;
import io.temporal.workflow.WorkflowInterface;
import io.temporal.workflow.WorkflowMethod;

@WorkflowInterface
public interface FoodWorkflow {

  @WorkflowMethod
  public boolean order(FoodOrder order);
}
