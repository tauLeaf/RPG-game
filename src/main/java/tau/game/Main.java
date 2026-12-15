package tau.game;

import tau.game.field.buildings.BuildingType;
import tau.game.field.objects.Camp;
import tau.game.logger.*;
import tau.game.logger.formatter.CsvFormatter;
import tau.game.logger.formatter.JsonFormatter;
import tau.game.logger.formatter.TextFormatter;
import tau.game.save_system.*;
import tau.game.units.UnitType;
import tau.game.util.GameFieldDraw;
import tau.game.util.Identifier;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException {
        ScriptN4.script1();
        ScriptN4.script2();
//        ScriptN4.script3();
        ScriptN4.script4();
    }
}