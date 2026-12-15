package tau.game.util.handler;

import tau.game.GameFacade;
import tau.game.logger.LogLevelType;
import tau.game.logger.Logger;

import java.io.IOException;

public abstract class Handler {
    protected Handler next;
    protected GameFacade facade;
    protected Logger logger;

    public Handler(GameFacade facade, Logger logger) {
        this.facade = facade;
        this.logger = logger;
    }

    public abstract void handle(String[] input) throws IOException;

    public Handler setNext(Handler next) {
        this.next = next;
        return next;
    }
}
