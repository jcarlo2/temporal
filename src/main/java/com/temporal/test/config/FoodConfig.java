package com.temporal.test.config;

import com.temporal.test.activity.impl.FoodActivityImpl;
import com.temporal.test.workflow.impl.FoodWorkflowImpl;
import io.temporal.client.WorkflowClient;
import io.temporal.serviceclient.WorkflowServiceStubs;
import io.temporal.serviceclient.WorkflowServiceStubsOptions;
import io.temporal.worker.Worker;
import io.temporal.worker.WorkerFactory;
import jakarta.annotation.PostConstruct;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FoodConfig {

  @Bean
  public WorkerFactory foodFactory(WorkflowServiceStubs serviceStubs) {
    WorkflowClient client = WorkflowClient.newInstance(serviceStubs);
    WorkerFactory factory = WorkerFactory.newInstance(client);

    Worker worker = factory.newWorker("FOOD_ORDER_QUEUE");
    worker.registerWorkflowImplementationTypes(FoodWorkflowImpl.class);
    worker.registerActivitiesImplementations(new FoodActivityImpl());
    factory.start();
    return factory;
  }

  @Bean
  public WorkflowServiceStubs serviceStub() {
    return WorkflowServiceStubs.newServiceStubs(
      WorkflowServiceStubsOptions.newBuilder()
        .setTarget("localhost:7233") // Temporal Frontend endpoint
        .build()
    );
  }
}
