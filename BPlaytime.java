import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class BPlaytime here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class BPlaytime extends World
{
    private String [] bsnd = {"bE","bA","bD","bG",};
    private String [] bkey = {"left", "up", "down", "right"}; 
    private String [] bnote = {"E", "A", "D", "G"};
    private String [] notes = {"F", "A", "C", "E", "E", "G", "B", "D", "F"};
    private Notes [] song = new Notes[5];
    private int songcount = -1;
    public BPlaytime()
    {    
        super(1200, 800, 1); 
        GreenfootImage image = getBackground();  
        image.scale(2400,1628);
        setBackground(image);
        prepare();
    }

    public boolean checkSong(BStrings s)
    {
        songcount++;
        if (songcount>=5)
        {
            if (s.cash.getValue()>=35)
            {
                Greenfoot.setWorld(new End1());
            }
            else Greenfoot.setWorld(new End2());
            return false;
        }
        else if (song[songcount].getNotes().equals(s.getNote()))
        {
            return true;
        }
        return false;
    }

    public void prepare()
    {
        Label notes = new Label ("Notes", 45);
        addObject(notes, 100, 560);
        Label keys = new Label ("Keyboard", 30);
        addObject(keys, 100, 600);
        Body ba = new Body();
        addObject(ba, 575, 700);
        bass();
        Sheet sh = new Sheet();
        addObject(sh, 650, 200);
        notes();
        Menu menu = new Menu();
        addObject(menu, 50, 50);
    }

    public void notes()
    {
        for (int i=0; i<5; i++)
        {
            int y = (13*((Greenfoot.getRandomNumber(10))+1))+231;
            song[i] = new Notes(notes[i]);
            addObject(song[i], 350+i*100, y);
            if (y==335||y==348||y==244||y==296)
            {
                removeObject(song[i]);
                addObject(song[i], 350+i*100, 257);
            }
        }
    }

    public void bass()
    {
        Counter counter1 = new Counter("Cash: ");
        addObject(counter1, 1100, 750-20);
        for (int i=0; i<bkey.length; i++)
        {
            BStrings s = new BStrings(bkey[i], bsnd[i], bnote[i], counter1); 
            addObject(s, 459+i*(60), 170+400);
        }
    }
}
