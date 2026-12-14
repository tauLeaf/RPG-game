package tau.game;

import tau.game.field.buildings.BuildingType;
import tau.game.field.objects.Camp;
import tau.game.logger.ConsoleLogger;
import tau.game.logger.Logger;
import tau.game.units.UnitType;
import tau.game.util.GameFieldDraw;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Logger logger = new ConsoleLogger();

        GameMediator mediator = new GameMediator(8, 8, logger);
        mediator.createBase(0, 0);

        GameFacade facade = new GameFacade(mediator, logger);

        GameFieldDraw.drawField(mediator);

        Scanner scanner = new Scanner(System.in);
        String input = "";

        while (!input.equals("exit")) {
            System.out.print("input: ");
            input = scanner.nextLine();

            facade.processInput(input);

            GameFieldDraw.drawField(mediator);
        }


    }
}