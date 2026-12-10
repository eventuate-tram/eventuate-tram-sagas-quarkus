package io.eventuate.examples.tram.sagas.ordersandcustomers.quarkus.customers.domain;

import io.eventuate.examples.tram.sagas.ordersandcustomers.customers.domain.Customer;
import io.eventuate.examples.tram.sagas.ordersandcustomers.customers.domain.CustomerDao;

import jakarta.inject.Singleton;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;

@Singleton
public class CustomerDaoImpl implements CustomerDao {

  @PersistenceContext
  EntityManager entityManager;

  @Override
  public Customer findById(long id) {
    return entityManager.find(Customer.class, id);
  }

  @Override
  @Transactional
  public Customer save(Customer customer) {
    entityManager.persist(customer);
    return customer;
  }
}
