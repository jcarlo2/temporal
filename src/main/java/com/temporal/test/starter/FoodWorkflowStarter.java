package com.temporal.test.starter;

import com.temporal.test.model.FoodOrder;
import com.temporal.test.workflow.FoodWorkflow;
import io.temporal.client.WorkflowClient;
import io.temporal.client.WorkflowOptions;
import io.temporal.serviceclient.WorkflowServiceStubs;
import io.temporal.workflow.Workflow;
import org.springframework.stereotype.Service;

@Service
public class FoodWorkflowStarter {

  private final WorkflowServiceStubs serviceStubs;

  public FoodWorkflowStarter(WorkflowServiceStubs serviceStubs) {
    this.serviceStubs = serviceStubs;
  }

  public void startWorkflow(FoodOrder order) {
    WorkflowClient client = WorkflowClient.newInstance(serviceStubs);
    FoodWorkflow foodWorkflow = client.newWorkflowStub(
      FoodWorkflow.class,
      WorkflowOptions.newBuilder()
        .setTaskQueue("FOOD_ORDER_QUEUE")
        .setWorkflowId("food_order_" + order.getId() + "_" + System.currentTimeMillis())
        .build()
    );
    WorkflowClient.start(foodWorkflow::order, order);
  }
}
