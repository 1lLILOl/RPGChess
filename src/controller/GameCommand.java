package controller;

import java.util.List;
import java.util.ArrayList;

public class GameCommand {
  private static String type;
  private static List<String> args;

  public void gameCommand(String type, List<String> args) {
    this.type = type;
    this.args = args;
  }

  public static String getType() { 
    return type; 
  }
  public static List<String> getArgs() {
    return args; 
  }
}