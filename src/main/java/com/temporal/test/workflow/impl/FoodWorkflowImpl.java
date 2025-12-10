package com.temporal.test.workflow.impl;

import com.temporal.test.activity.FoodActivity;
import com.temporal.test.model.FoodOrder;
import com.temporal.test.workflow.FoodWorkflow;
import io.temporal.activity.ActivityOptions;
import io.temporal.common.RetryOptions;
import io.temporal.workflow.Workflow;

import java.time.Duration;

public class FoodWorkflowImpl implements FoodWorkflow {

  @Override
  public boolean order(FoodOrder order) {
    RetryOptions retryOptions = RetryOptions
      .newBuilder()
      .setMaximumAttempts(3)
      .build();

    ActivityOptions activityOptions = ActivityOptions
      .newBuilder()
      .setStartToCloseTimeout(Duration.ofSeconds(5))
      .setRetryOptions(retryOptions)
      .build();

    FoodActivity foodActivity = Workflow.newActivityStub(FoodActivity.class, activityOptions);
    return foodActivity.order(order);
  }
}
