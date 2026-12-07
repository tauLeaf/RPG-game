package tau.game.util.handler;

import tau.game.GameFacade;

public abstract class Handler {
    protected Handler next;
    protected GameFacade facade;

    public Handler(GameFacade facade) {
        this.facade = facade;
    }

    public abstract void handle(String[] input);

    public Handler setNext(Handler next) {
        this.next = next;
        return next;
    }
}
