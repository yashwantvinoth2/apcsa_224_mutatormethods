/*
 * Activity 2.2.2
 * 
 * A Player class the PhraseSolverGame
 */
import java.util.Scanner;

public class Player
{
  /* your code here - attributes */
  private int points;
  private String name;
  /* your code here - constructor(s) */ 
  public Player()
  {
  Scanner input = new Scanner(System.in);
  System.out.print("Enter player name: ");
  name = input.nextLine();
  points = 0;
  System.out.println("Welcome to the game, " + name + "!");
  }

  public Player(String inputName)
{
  name = inputName;
  points = 0;
  System.out.println("Welcome to the game, " + name + "!");
}
  /* your code here - accessor(s) */ 
  public int getPoints()
  {
    return points;
  }

  public String getName()
  {
    return name;
  }

  /* your code here - mutator(s) */ 
  public void addPoints(int points)
  {
    this.points += points;
  }
  public void winGame()
  {
    System.out.println("Congratulations! You have won the game with a total of " + points + " points!");
  }
  }