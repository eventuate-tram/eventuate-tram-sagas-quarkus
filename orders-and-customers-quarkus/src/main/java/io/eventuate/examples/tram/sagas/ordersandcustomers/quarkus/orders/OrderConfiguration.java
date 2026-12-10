package io.eventuate.examples.tram.sagas.ordersandcustomers.quarkus.orders;

import io.eventuate.common.database.jdbc.EventuateTransactionTemplate;
import io.eventuate.examples.tram.sagas.ordersandcustomers.orders.domain.OrderDao;
import io.eventuate.examples.tram.sagas.ordersandcustomers.orders.sagas.createorder.CreateOrderSaga;
import io.eventuate.examples.tram.sagas.ordersandcustomers.orders.sagas.createorder.CreateOrderSagaData;
import io.eventuate.examples.tram.sagas.ordersandcustomers.orders.sagas.createorder.LocalCreateOrderSaga;
import io.eventuate.examples.tram.sagas.ordersandcustomers.orders.sagas.createorder.LocalCreateOrderSagaData;
import io.eventuate.examples.tram.sagas.ordersandcustomers.orders.service.OrderCommandHandler;
import io.eventuate.examples.tram.sagas.ordersandcustomers.orders.service.OrderService;
import io.eventuate.tram.commands.consumer.CommandDispatcher;
import io.eventuate.tram.commands.producer.CommandProducer;
import io.eventuate.tram.events.publisher.DomainEventPublisher;
import io.eventuate.tram.messaging.consumer.MessageConsumer;
import io.eventuate.tram.sagas.common.SagaLockManager;
import io.eventuate.tram.sagas.orchestration.*;
import io.eventuate.tram.sagas.participant.SagaCommandDispatcherFactory;

import jakarta.inject.Named;
import jakarta.inject.Singleton;

@Singleton
public class OrderConfiguration {

  @Singleton
  public OrderService orderService(OrderDao orderDao,
                                   EventuateTransactionTemplate eventuateTransactionTemplate,
                                   SagaInstanceFactory sagaInstanceFactory,
                                   @Named("localCreateOrderSaga") LocalCreateOrderSaga localCreateOrderSaga,
                                   @Named("createOrderSaga") CreateOrderSaga createOrderSaga) {
    return new OrderService(orderDao, eventuateTransactionTemplate, sagaInstanceFactory, localCreateOrderSaga, createOrderSaga);
  }

  @Singleton
  @Named("createOrderSaga")
  public CreateOrderSaga createOrderSaga(DomainEventPublisher domainEventPublisher) {
    return new CreateOrderSaga(domainEventPublisher);
  }

  @Singleton
  @Named("localCreateOrderSaga")
  public LocalCreateOrderSaga localCreateOrderSaga(DomainEventPublisher domainEventPublisher, OrderDao orderDao) {
    return new LocalCreateOrderSaga(domainEventPublisher, orderDao);
  }

  @Singleton
  public OrderCommandHandler orderCommandHandler(OrderDao orderDao) {
    return new OrderCommandHandler(orderDao);
  }

  @Singleton
  public CommandDispatcher orderCommandDispatcher(OrderCommandHandler target, SagaCommandDispatcherFactory sagaCommandDispatcherFactory) {
    return sagaCommandDispatcherFactory.make("orderCommandDispatcher", target.commandHandlerDefinitions());
  }

}
