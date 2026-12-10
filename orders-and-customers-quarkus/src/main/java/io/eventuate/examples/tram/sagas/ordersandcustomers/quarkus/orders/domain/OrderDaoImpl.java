package io.eventuate.examples.tram.sagas.ordersandcustomers.quarkus.orders.domain;

import io.eventuate.examples.tram.sagas.ordersandcustomers.orders.domain.Order;
import io.eventuate.examples.tram.sagas.ordersandcustomers.orders.domain.OrderDao;

import jakarta.inject.Singleton;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;

@Singleton
public class OrderDaoImpl implements OrderDao {

  @PersistenceContext
  EntityManager entityManager;

  @Override
  public Order findById(long id) {
    return entityManager.find(Order.class, id);
  }

  @Override
  @Transactional
  public Order save(Order order) {
    entityManager.persist(order);
    return order;
  }
}
