package io.eventuate.tram.quarkus.events.subscriber;

import io.eventuate.tram.events.subscriber.DomainEventDispatcher;
import io.quarkus.runtime.Startup;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import jakarta.annotation.PostConstruct;
import jakarta.enterprise.inject.Instance;
import jakarta.inject.Inject;
import jakarta.inject.Singleton;

@Startup
@Singleton
public class DomainEventDispatcherInitializer {
  private Logger logger = LoggerFactory.getLogger(getClass());

  @Inject
  Instance<DomainEventDispatcher> domainEventDispatchers;

  @PostConstruct
  public void init() {
    logger.info("Initializing domain event dispatchers");
    domainEventDispatchers.stream().forEach(DomainEventDispatcher::initialize);
    logger.info("Initialized domain event dispatchers");
  }
}
