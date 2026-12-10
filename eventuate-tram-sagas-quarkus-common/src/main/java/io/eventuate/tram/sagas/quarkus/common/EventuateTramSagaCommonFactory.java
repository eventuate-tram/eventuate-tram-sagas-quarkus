package io.eventuate.tram.sagas.quarkus.common;

import io.eventuate.common.database.jdbc.EventuateJdbcStatementExecutor;
import io.eventuate.common.database.jdbc.EventuateSchema;
import io.eventuate.tram.sagas.common.SagaLockManager;
import io.eventuate.tram.sagas.common.SagaLockManagerImpl;

import jakarta.inject.Singleton;

@Singleton
public class EventuateTramSagaCommonFactory {

  @Singleton
  public SagaLockManager sagaLockManager(EventuateJdbcStatementExecutor eventuateJdbcStatementExecutor,
                                         EventuateSchema eventuateSchema) {
    return new SagaLockManagerImpl(eventuateJdbcStatementExecutor, eventuateSchema);
  }
}