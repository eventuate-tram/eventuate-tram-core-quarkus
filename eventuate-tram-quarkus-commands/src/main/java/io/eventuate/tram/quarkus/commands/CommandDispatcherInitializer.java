package io.eventuate.tram.quarkus.commands;

import io.eventuate.tram.commands.consumer.CommandDispatcher;
import io.quarkus.runtime.Startup;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import jakarta.annotation.PostConstruct;
import jakarta.enterprise.inject.Instance;
import jakarta.inject.Inject;
import jakarta.inject.Singleton;

@Startup
@Singleton
public class CommandDispatcherInitializer {
  private Logger logger = LoggerFactory.getLogger(getClass());

  @Inject
  Instance<CommandDispatcher> commandDispatchers;

  @PostConstruct
  public void init() {
    logger.info("initializing command dispatchers");
    commandDispatchers.stream().forEach(CommandDispatcher::initialize);
    logger.info("initialized command dispatchers");
  }
}
