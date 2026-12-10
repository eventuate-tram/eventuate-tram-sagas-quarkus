package io.eventuate.tram.sagas.quarkus.inmemory;

import io.eventuate.common.database.inmemorydatabase.EventuateDatabaseScriptSupplier;

import jakarta.inject.Named;
import jakarta.inject.Singleton;
import java.util.Collections;

@Singleton
public class TramSagaInMemoryConfiguration {
  @Singleton
  @Named("TramSagasEventuateDatabaseScriptSupplier")
  public EventuateDatabaseScriptSupplier eventuateCommonInMemoryScriptSupplierForEventuateTramSagas() {
    return () -> Collections.singletonList("eventuate-tram-sagas-embedded.sql");
  }
}
