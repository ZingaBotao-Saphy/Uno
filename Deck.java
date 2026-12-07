import java.util.ArrayList;

public class Deck{
    private Game game;
    ArrayList<Card> cards = new ArrayList<>();
    int firstCards = 7;
    
    public Deck(Game game){
        this.game = game;
    }

    public void createDeck(){
        ArrayList<Card> sortedCards = new ArrayList<>();
        
        int number = -1;
        int destination = 1;
        int drawNumber = 0;
        
        int COLOUR_MAX = 19;
        int SPECIAL_MAX = 8;
        int SPECIAL_COLOUR_MAX = 2;
        int WILD_DRAW_MAX = 4;

        // Add Coloured Cards
        for (int c = 0; c < COLOUR.values().length - 1; c++){ 

            number = 0;
            // Add Number Cards
            for (int i = 0; i <= COLOUR_MAX; i++){ 
                ArrayList<FACE> faces = new ArrayList<>();
                faces.add(FACE.NUMBER);
                Card card = new Card(faces, COLOUR.values()[c], number, drawNumber, destination); 
                sortedCards.add(card);
                number++;
                if (number > 9){
                    number = 0;
                }
            }
            number = -1; //actual default

            // Add Special Cards
            for (int i = 0; i < SPECIAL_COLOUR_MAX; i++){ //-2 to exclude black
                for (int s = 1; s < FACE.values().length - 2; s++){

                    switch (FACE.values()[s]){
                        case REVERSE -> destination = -1;
                        case DRAW -> {
                            drawNumber = 2;
                            number = 2;
                        }
                        default -> {
                            number = -1;
                            drawNumber = 0;
                            destination = 1;
                        }
                    }

                    ArrayList<FACE> faces = new ArrayList<>();
                    faces.add(FACE.values()[s]);
                    Card card = new Card(faces, COLOUR.values()[c], number, drawNumber, destination);
                    sortedCards.add(card);
                }
            }
            
        }
        
        // Add Wild Cards
        for (int i = 0; i < SPECIAL_MAX; i++){
            ArrayList<FACE> faces = new ArrayList<>();
            faces.add(FACE.WILD);
            Card card = new Card(faces, COLOUR.BLACK, number, drawNumber, destination);
            sortedCards.add(card);
        }

        // Add Wild Draw Cards
        for (int i = 0; i < WILD_DRAW_MAX; i++){
            ArrayList<FACE> faces = new ArrayList<>();
            faces.add(FACE.WILD);
            faces.add(FACE.DRAW);
            Card card = new Card(faces, COLOUR.BLACK, number, 4, destination);
            sortedCards.add(card);
        }

        // Shuffle Deck
        cards = game.stack.shuffle(sortedCards);
    }

    public void placeTopCard(){
        Card topCard;
        while (true){ 
            topCard = cards.removeLast();
            if (!(topCard.face.contains(FACE.WILD))){
                break;
            }
        }
        game.stack.cards.add(topCard);
        System.out.println("Top card: " + topCard.display());
    }
    public void dealCards(){
        for (int i = 0; i <= firstCards; i++){
            for (Player p : game.players){
                p.cards.add(cards.removeLast());
            }
        }
<<<<<<< HEAD
        Card topCard = cards.removeLast();
        game.stack.cards.add(topCard);
        System.out.println(topCard.display() + "\n");
=======
>>>>>>> ea21bdbaca13eaef1bb290af2b4182b8c7083591
    }

    public ArrayList<Card> drawCards(int drawNumber){
        ArrayList<Card> drawnCards = new ArrayList<>();

        System.out.println("Drawing " + drawNumber + " cards...");
        if (drawNumber > cards.size()){
            cards = game.stack.shuffle(game.stack.cards);
        }

        System.out.println("\nCards drawn:");
        for (int i = 0; i < drawNumber; i++){
            Card drawnCard = cards.removeLast();
            drawnCards.add(drawnCard);
            System.out.println(drawnCard.display());
        }
        System.out.println("");
        return drawnCards;
    }

}