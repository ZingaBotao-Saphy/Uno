import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Random;
import java.util.Scanner;

public class Game{
    Scanner scanner = new Scanner(System.in);
    Random random = new Random();
    ArrayList<Player> players = new ArrayList<>();
    ArrayList<Player> winners = new ArrayList<>();
    Deck deck;
    Stack stack;
    int turn = 0;
    int direction = 1;
    int devMode = 1;

    public Game() {
        stack = new Stack();       
        deck = new Deck(this);
    }

    private Player getCurrentPlayer(){
        if (!players.isEmpty()){
            return players.get(turn);
        }
        else{
            return null;
        }
    }

    private void insertPlayers(){
        int playerAmount;
        int currentIndex;
        String playerName;
        ArrayList<String> names = new ArrayList<>();
        int j = 0;
        System.out.print("\033[H\033[2J\n");
        System.out.print("Number of players (2-10): ");
        while (true){ 
            try{
                playerAmount = scanner.nextInt(); 
                scanner.nextLine();
                if (playerAmount > 1 && playerAmount < 11){
                    break;
                }
            } 
            catch (InputMismatchException e){
                scanner.nextLine();
            }
            System.out.print("Number of players (2-10): ");
        }

        System.out.print("\033[H\033[2J\n");
        for (int i = 0; i < playerAmount; i++){
            System.out.print("Player " + i + " name: ");
            playerName = scanner.nextLine();
            
            while (true){ 
                if (playerName.length() <= 0){
                    System.out.print("Name cannot be empty: ");
                    playerName = scanner.nextLine();
                }
                else if (names.contains(playerName)){
                    System.out.print(playerName + " already exists, choose a different name: ");
                    playerName = scanner.nextLine();
                }
                else{
                    break;
                }
            }
            names.add(playerName);
        }
        
        while (!names.isEmpty()){
            int k = j + 1;
            currentIndex = random.nextInt(names.size());
            String name = names.get(currentIndex);
            Player player = new Player(name, this);
            players.add(player);
            names.remove(name);
            j++;
        }
        System.out.print("\033[H\033[2J\n");
    }

    private void setCardAmount(){
        int firstCards;
        int maxFirstCards = (int) Math.floor((deck.cards.size())/players.size());
        System.out.println("Each player gets " + deck.firstCards + " cards. Would you like to change it? (1-" + maxFirstCards + ")");
        while (true){ 
            try{
                firstCards = scanner.nextInt(); 
                scanner.nextLine();
                if (firstCards >= 1 && firstCards <= maxFirstCards){
                    break;
                }
            } 
            catch (InputMismatchException e){
                scanner.nextLine();
            }
            System.out.print("Input a number in this range(1-" + maxFirstCards + ")");
        }
        System.out.print("\033[H\033[2J\n");
    }

    public void startGame(){
        System.out.print("\033[H\033[2J\n");
        System.out.println("                                                                                                    \r\n" + //
                        "                                                                                                    \r\n" + //
                        "                                                                                                    \r\n" + //
                        "                                                                                                    \r\n" + //
                        "                                                                                                    \r\n" + //
                        "                                                      @@@@@@@@@@@@                                  \r\n" + //
                        "                                              @@@@@@@@@@@@@@@@@@@@@@@@@@@@                          \r\n" + //
                        "                                         @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@   @@@@@                    \r\n" + //
                        "                                     @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@ @@@@@@     @@@@@               \r\n" + //
                        "                                  @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@  @@@              @@@             \r\n" + //
                        "                               @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@ @@@                   @@           \r\n" + //
                        "                             @@@@@@@@@@@@@@@@@@@@@@@@@ @@@@ @@ @@@        @@@@@@        @@@         \r\n" + //
                        "                          @@@@@@@@@@@@@@@@@@@@@@@  @@@@@  @@ @@@@       @@@@@@@@@@       @@         \r\n" + //
                        "                        @@@@@@@@@@@@@@@@@@@@@@@@ @@@@     @@@@@@      @@@@@@@@@@@@@@      @@        \r\n" + //
                        "                      @@@@@@@@@@@@@@@@@ @@@@@@ @@@@@@      @@@@@     @@     @@@@@@@@@      @@       \r\n" + //
                        "                     @@@@@@@@@@@@@  @@@@@@ @@@ @@@@@@@      @@@      @@ @@@@@@@@@@@@@@      @       \r\n" + //
                        "                   @@@@@@@@@@  @@@@@     @@@  @ @@@@@@       @@      @@ @@@@@@@ @@@@@@      @@      \r\n" + //
                        "                 @@@@@@@@ @@@@@@@@@         @@@  @@@@@@      @@@     @@ @@@@@@@@@@@@@@      @@      \r\n" + //
                        "                @@@@@@ @@@@     @@@@           @@@@@@@@@      @@      @@ @@@@@@@ @@@@@      @       \r\n" + //
                        "               @@@@@@ @@@@@      @@@             @@@@@@@@      @@      @@@@@@@@@ @@@@      @@       \r\n" + //
                        "            @@@@@@@@ @@@@@@@      @@@               @@@@@      @@@       @@@   @@@@       @@        \r\n" + //
                        "       @@@@@   @ @@@@ @@@@@@       @@       @@         @@@      @@@         @@@@         @@         \r\n" + //
                        "     @@@@      @@ @@@@ @@@@@@      @@@      @@@@                @@@@                    @@          \r\n" + //
                        "    @@@@@@      @@@@@@ @@@@@@@      @@@      @@@@@@              @@@@@@               @@@           \r\n" + //
                        "    @@@@@@@      @@@@@@ @@@@@@@      @@@      @@@@@@@@            @@@@@@@@@      @@@@@@             \r\n" + //
                        "    @@@@@@@      @@ @@@@@@@@@@@      @@@      @@@@@@@@@@           @@@@@@@@@@@@@@@@@@               \r\n" + //
                        "     @@@@@@@      @@ @@@ @@@@@@@      @@@      @@@@@@@@@@@@        @@@@@@@@@@@@@@@@                 \r\n" + //
                        "      @@@@@@@     @@@@@@@ @@@@@@@     @@@@     @@@@@@@@@@@@@@@    @@@@  @@@@@                       \r\n" + //
                        "      @@@@@@@@     @@ @@@@ @@@@@@      @@@      @@  @@@@@@@@@@@@@@@@ @@@@@@@@@@@                    \r\n" + //
                        "       @@@@@@@      @@ @@@ @@@@@@      @@@@      @@ @@ @@@@@@@@@@@ @@@@@@@@@@@                      \r\n" + //
                        "        @@@@@@@      @@ @@@ @@@@      @@@@@@     @@ @@@@@ @@@@  @@@@@@@@@@@@@                       \r\n" + //
                        "         @@@@@@@      @@@@@@@@@       @@@@@@  @@@@@ @@@@@@@@@@@@@@@@@@@@@@@                         \r\n" + //
                        "         @@@@@@@@                    @@@@@@@@@@@@@ @@@@@@@@@@@@@@@@@@@@@@                           \r\n" + //
                        "          @@@@@@@@                 @@@ @@@@@@@@@ @@@@@@@@@@@@@@@@@@@@@@                             \r\n" + //
                        "           @@@@@@@@@             @@@ @@ @@@  @@@@@@@@@@@@@@@@@@@@@@@@                               \r\n" + //
                        "            @@@@@@@@@@@@@@@@@@@@@@ @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@                                  \r\n" + //
                        "              @@@@@@@@@@@@@@@@@@ @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@                                     \r\n" + //
                        "                @@@@@@@@@@@@@@ @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@                                       \r\n" + //
                        "                           @@@@@@@@@@@@@@@@@@@@@@@@@@@@@                                            \r\n" + //
                        "                     @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@                                                \r\n" + //
                        "                          @@@@@@@@@@@@@@@@@@@                                                       \r\n" + //
                        "                                                                                                    \r\n" + //
                        "                                                                                                    \r\n" + //
                        "                                                                                                    \r\n" + //
                        ".______    __  .__   __.  _______   ______       _______  _______   __  .___________. __    ______   .__   __.\r\n" + //
                        "|   _  \\  |  | |  \\ |  | |   ____| /  __  \\     |   ____||       \\ |  | |           ||  |  /  __  \\  |  \\ |  |\r\n" + //
                        "|  |_)  | |  | |   \\|  | |  |__   |  |  |  |    |  |__   |  .--.  ||  | `---|  |----`|  | |  |  |  | |   \\|  |\r\n" + //
                        "|   _  <  |  | |  . `  | |   __|  |  |  |  |    |   __|  |  |  |  ||  |     |  |     |  | |  |  |  | |  . `  |\r\n" + //
                        "|  |_)  | |  | |  |\\   | |  |     |  `--'  |    |  |____ |  '--'  ||  |     |  |     |  | |  `--'  | |  |\\   |\r\n" + //
                        "|______/  |__| |__| \\__| |__|      \\______/     |_______||_______/ |__|     |__|     |__|  \\______/  |__| \\__|\r\n" + //
                        "                                                                                                    \r\n" + //
                        "                                                                                                    \r\n" + //
                        "                                                                                                    \r\n" + //
                        "                                                                                                    \r\n" + //
                        "                                                                                                    "); // make an ascii here
        try {
            Thread.sleep(5000 * devMode);
        } 
        catch (InterruptedException e){
            Thread.currentThread().interrupt();
        }
        deck.createDeck();
        insertPlayers();
        setCardAmount();
        deck.dealCards();
        System.out.println("First player is: " + getCurrentPlayer().name + "\n");
        try {
            Thread.sleep(2000 * devMode);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        getCurrentPlayer().selectCard(true);
    }

    private void EndGame(){
        scanner.close();
        System.out.println("Game over!"); // make the ascii here too
        for (int i = 0; i < winners.size(); i++){
            System.out.println(i + ":" + winners.get(i).name); // maybe a podium
        }
    }

    public void changeTurn(){
        int skip = 0;
        Card topCard = stack.getTopCard();

        if (topCard.face.contains(FACE.REVERSE)){
            direction = -(direction);
        }
        else if (topCard.face.contains(FACE.SKIP)){
            skip = 1;
        }

        turn = turn + direction + (skip * direction);

        if (turn < 0){
            turn = players.size() + turn;
        }
        else if (turn >= players.size()){
            turn = turn - players.size();
        }

        Player currentPlayer = getCurrentPlayer();
        System.out.println("Player: " + currentPlayer.name + "\n");
        try {
            Thread.sleep(4000 * devMode);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        if (topCard.face.contains(FACE.DRAW)){
            currentPlayer.cards.addAll(deck.drawCards(topCard.drawNumber));
        }
        currentPlayer.selectCard(true);
    }

   // need to figure out how this works with draw card
    public void unoSystem(Player player){
        if (player.cards.size() == 1){ 
            if (player.unoCall){
                System.out.println(player.name + " has UNO card left.");
            }
            else{
                System.out.println(player.name + " didn't call UNO.");
                player.cards.addAll(deck.drawCards(2));
                changeTurn();
            }  
        }
        else if (player.unoCall && player.cards.size() != 1){
            System.out.println("You don't have one card...");
        }

  
    }

    public void playerWon(){
        if (winners.isEmpty()){
            System.out.println(getCurrentPlayer().name + " won!");
        }
        else{
            System.out.println(getCurrentPlayer().name + " finished!");
        }
        winners.add(getCurrentPlayer());
        if (players.size() > 1){
            players.remove(turn);
            turn = turn + direction;
            changeTurn();
        }
        else{
            EndGame();
        }

    }

    String startAscii = "                                                                                                    \r\n" + //
                        "                                                                                                    \r\n" + //
                        "                                                                                                    \r\n" + //
                        "                                                                                                    \r\n" + //
                        "                                                                                                    \r\n" + //
                        "                                                      @@@@@@@@@@@@                                  \r\n" + //
                        "                                              @@@@@@@@@@@@@@@@@@@@@@@@@@@@                          \r\n" + //
                        "                                         @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@   @@@@@                    \r\n" + //
                        "                                     @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@ @@@@@@     @@@@@               \r\n" + //
                        "                                  @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@  @@@              @@@             \r\n" + //
                        "                               @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@ @@@                   @@           \r\n" + //
                        "                             @@@@@@@@@@@@@@@@@@@@@@@@@ @@@@ @@ @@@        @@@@@@        @@@         \r\n" + //
                        "                          @@@@@@@@@@@@@@@@@@@@@@@  @@@@@  @@ @@@@       @@@@@@@@@@       @@         \r\n" + //
                        "                        @@@@@@@@@@@@@@@@@@@@@@@@ @@@@     @@@@@@      @@@@@@@@@@@@@@      @@        \r\n" + //
                        "                      @@@@@@@@@@@@@@@@@ @@@@@@ @@@@@@      @@@@@     @@     @@@@@@@@@      @@       \r\n" + //
                        "                     @@@@@@@@@@@@@  @@@@@@ @@@ @@@@@@@      @@@      @@ @@@@@@@@@@@@@@      @       \r\n" + //
                        "                   @@@@@@@@@@  @@@@@     @@@  @ @@@@@@       @@      @@ @@@@@@@ @@@@@@      @@      \r\n" + //
                        "                 @@@@@@@@ @@@@@@@@@         @@@  @@@@@@      @@@     @@ @@@@@@@@@@@@@@      @@      \r\n" + //
                        "                @@@@@@ @@@@     @@@@           @@@@@@@@@      @@      @@ @@@@@@@ @@@@@      @       \r\n" + //
                        "               @@@@@@ @@@@@      @@@             @@@@@@@@      @@      @@@@@@@@@ @@@@      @@       \r\n" + //
                        "            @@@@@@@@ @@@@@@@      @@@               @@@@@      @@@       @@@   @@@@       @@        \r\n" + //
                        "       @@@@@   @ @@@@ @@@@@@       @@       @@         @@@      @@@         @@@@         @@         \r\n" + //
                        "     @@@@      @@ @@@@ @@@@@@      @@@      @@@@                @@@@                    @@          \r\n" + //
                        "    @@@@@@      @@@@@@ @@@@@@@      @@@      @@@@@@              @@@@@@               @@@           \r\n" + //
                        "    @@@@@@@      @@@@@@ @@@@@@@      @@@      @@@@@@@@            @@@@@@@@@      @@@@@@             \r\n" + //
                        "    @@@@@@@      @@ @@@@@@@@@@@      @@@      @@@@@@@@@@           @@@@@@@@@@@@@@@@@@               \r\n" + //
                        "     @@@@@@@      @@ @@@ @@@@@@@      @@@      @@@@@@@@@@@@        @@@@@@@@@@@@@@@@                 \r\n" + //
                        "      @@@@@@@     @@@@@@@ @@@@@@@     @@@@     @@@@@@@@@@@@@@@    @@@@  @@@@@                       \r\n" + //
                        "      @@@@@@@@     @@ @@@@ @@@@@@      @@@      @@  @@@@@@@@@@@@@@@@ @@@@@@@@@@@                    \r\n" + //
                        "       @@@@@@@      @@ @@@ @@@@@@      @@@@      @@ @@ @@@@@@@@@@@ @@@@@@@@@@@                      \r\n" + //
                        "        @@@@@@@      @@ @@@ @@@@      @@@@@@     @@ @@@@@ @@@@  @@@@@@@@@@@@@                       \r\n" + //
                        "         @@@@@@@      @@@@@@@@@       @@@@@@  @@@@@ @@@@@@@@@@@@@@@@@@@@@@@                         \r\n" + //
                        "         @@@@@@@@                    @@@@@@@@@@@@@ @@@@@@@@@@@@@@@@@@@@@@                           \r\n" + //
                        "          @@@@@@@@                 @@@ @@@@@@@@@ @@@@@@@@@@@@@@@@@@@@@@                             \r\n" + //
                        "           @@@@@@@@@             @@@ @@ @@@  @@@@@@@@@@@@@@@@@@@@@@@@                               \r\n" + //
                        "            @@@@@@@@@@@@@@@@@@@@@@ @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@                                  \r\n" + //
                        "              @@@@@@@@@@@@@@@@@@ @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@                                     \r\n" + //
                        "                @@@@@@@@@@@@@@ @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@                                       \r\n" + //
                        "                           @@@@@@@@@@@@@@@@@@@@@@@@@@@@@                                            \r\n" + //
                        "                     @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@                                                \r\n" + //
                        "                          @@@@@@@@@@@@@@@@@@@                                                       \r\n" + //
                        "                                                                                                    \r\n" + //
                        "                                                                                                    \r\n" + //
                        "                                                                                                    \r\n"; //
                        // " $$$$$$$\  $$$$$$\ $$\   $$\ $$$$$$$$\  $$$$$$\        $$$$$$$$\ $$$$$$$\  $$$$$$\ $$$$$$$$\ $$$$$$\  $$$$$$\  $$\   $$\ \r\n" +
                        // " $$  __$$\ \_$$  _|$$$\  $$ |$$  _____|$$  __$$\       $$  _____|$$  __$$\ \_$$  _|\__$$  __|\_$$  _|$$  __$$\ $$$\  $$ | \r\n" +
                        // " $$ |  $$ |  $$ |  $$$$\ $$ |$$ |      $$ /  $$ |      $$ |      $$ |  $$ |  $$ |     $$ |     $$ |  $$ /  $$ |$$$$\ $$ | \r\n" +
                        // " $$$$$$$\ |  $$ |  $$ $$\$$ |$$$$$\    $$ |  $$ |      $$$$$\    $$ |  $$ |  $$ |     $$ |     $$ |  $$ |  $$ |$$ $$\$$ | \r\n" +
                        // " $$  __$$\   $$ |  $$ \$$$$ |$$  __|   $$ |  $$ |      $$  __|   $$ |  $$ |  $$ |     $$ |     $$ |  $$ |  $$ |$$ \$$$$ | \r\n" +
                        // " $$ |  $$ |  $$ |  $$ |\$$$ |$$ |      $$ |  $$ |      $$ |      $$ |  $$ |  $$ |     $$ |     $$ |  $$ |  $$ |$$ |\$$$ | \r\n" +
                        // " $$$$$$$  |$$$$$$\ $$ | \$$ |$$ |       $$$$$$  |      $$$$$$$$\ $$$$$$$  |$$$$$$\    $$ |   $$$$$$\  $$$$$$  |$$ | \$$ | \r\n" +
                        // " \_______/ \______|\__|  \__|\__|       \______/       \________|\_______/ \______|   \__|   \______| \______/ \__|  \__| \r\n";
                                                                                                                      
}

// len = 6
// 0 1 2 3 4 5 index

// no skip: skipIndex = 0, skip = 1
// with skip: skipIndex = 1, skip = 2
// direction -1
// (0)first gets (5 - skipIndex)last turn. 
// 4 3 2 1 0 5
// 5 4 3 2 1 0
// 0 1 2 3 4 5

// get turn of index + direction * skip

// direction 1
// (5)last gets (0 + skipIndex)first turn.
// 4 3 2 1 0 5
// 3 2 1 0 5 4
// 2 1 0 5 4 3


// skip, direction multiplied (in order)

// (0)first becomes (4)second last turn.
// 0 1 2 3 4 5
// 4 5 0 1 2 3

// get turn of index + -2(direction) GLOBAL

// (5)last becomes (1)second first turn.
// 4 5 0 1 2 3
// 0 1 2 3 4 5


// reverse
// 0 1 2 3 4 5
// 5 4 3 2 1 0
// two pointers with storage

// player won
// remove player with turn 0, every turn + index + direction // too hard im doing --turn * skip
// 0 1 2 3 4 5
// n 0 1 2 3 4

// 3 4 5 0 1 2
// 2 3 4 n 0 1

// 0 1 2 3 4 5
// n 2 3 4 1 0

// skip 
// 4 5 0 1 2 3
// 0 1 n 2 3 4

// 4 5 0 1 2 3
// 2 3 n 4 0 1