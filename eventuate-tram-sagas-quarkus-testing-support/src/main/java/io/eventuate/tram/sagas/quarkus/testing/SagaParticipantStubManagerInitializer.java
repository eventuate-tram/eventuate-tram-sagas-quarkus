package io.eventuate.tram.sagas.quarkus.testing;

import io.eventuate.tram.sagas.testing.SagaParticipantStubManager;
import io.quarkus.runtime.Startup;

import jakarta.annotation.PostConstruct;
import jakarta.enterprise.inject.Instance;
import jakarta.inject.Inject;
import jakarta.inject.Singleton;

@Startup
@Singleton
public class SagaParticipantStubManagerInitializer {

  @Inject
  Instance<SagaParticipantStubManager> sagaParticipantStubManagers;

  @PostConstruct
  public void init() {
    sagaParticipantStubManagers.stream().forEach(SagaParticipantStubManager::initialize);
  }
}
