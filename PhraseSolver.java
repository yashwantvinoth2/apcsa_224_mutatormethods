/*
 * Activity 2.2.2
 *
 *  The PhraseSolver class the PhraseSolverGame
 */
import java.util.Scanner;
 
public class PhraseSolver
{
  /* your code here - attributes */
 private Player player1;
 private Player player2;
 private Board board;
 private boolean solved;
 


  /* your code here - constructor(s) */
 public PhraseSolver()
 {
   player1 = new Player();
   player2 = new Player();
   board = new Board();
   solved = false;
 }



// accessors
 public Player getPlayer1()
{
  return player1;
}


public Player getPlayer2()
{
  return player2;
}


public Board getBoard()
{
  return board;
}

// mutators (2.2.4)
 public void setPlayer1(Player p1)
{
  player1 = p1;
}


public void setPlayer2(Player p2)
{
  player2 = p2;
}


public void setBoard(Board board)
{
  this.board = board;
}


public boolean isSolved()
{
  return solved;
}
  /* your code here - game logic methods */
  public void play() {
  Scanner input = new Scanner(System.in);
  Player currentPlayer = player1;
  boolean solved = false;
  
  while (!solved) {
    System.out.println("\nCurrent player: " + currentPlayer.getName());
    System.out.println("Phrase: " + board.getSolvedPhrase());
    System.out.println("Current letter value: " + board.getCurrentLetterValue());
    System.out.print("Enter a letter or solve the phrase: ");
    String guess = input.nextLine();
    if (guess.length() > 1) {
      if (board.isSolved(guess))
      {
        solved = true;
        System.out.println("\n" + board.getPhrase());
        currentPlayer.winGame();
      }
      else
      {
        System.out.println("Incorrect phrase!");
        if (currentPlayer == player1)
        {
          currentPlayer = player2;
        }
        else
        {
          currentPlayer = player1;
        }
        board.setLetterValue();
      }
    }
    else 
    {
      boolean foundLetter = board.guessLetter(guess);
      
      if (foundLetter)
      {
        System.out.println("Correct! You found the letter.");
        currentPlayer.addPoints(board.getCurrentLetterValue());
        System.out.println(currentPlayer.getName() + " now has " + currentPlayer.getPoints() + " points.");
      }
      else
      {
        System.out.println("Incorrect letter!");
        if (currentPlayer == player1)
        {
          currentPlayer = player2;
        }
        else
        {
          currentPlayer = player1;
        }
      }
      board.setLetterValue();
    }
  }
}
 
}
