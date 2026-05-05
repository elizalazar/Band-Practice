import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

public class KPlaytime extends World
{
    private String [] wsnd = {"2c", "2d","2e","2f","2g","3a","3b"};
    private String [] wkey = {"q", "w", "e", "r", "t", "y", "u"};
    private String [] blsnd = {"2c#","2d#",null,"2f#","2g#","3a#"};
    private String [] blkey = {"2", "3", null, "5", "6" ,"7"};
    private String [] wnote = {"C", "D", "E", "F", "G", "A", "B"};
    private String [] blnote = {"C#", "D#", null, "F#", "G#" ,"A#"};
    private String [] notes = {"F", "A", "C", "E", "E", "G", "B", "D", "F"};
    private Notes [] song = new Notes[5];
    private int songcount = -1;
    public KPlaytime()
    {    
        super(1200, 800, 1); 
        GreenfootImage image = getBackground();  
        image.scale(1200, 800);
        setBackground(image);
        prepare();
    }

    public boolean checkSong(Keys k)
    {
        songcount++;
        if (songcount>=5)
        {
            Greenfoot.setWorld(new GLevel2());
            return false;
        }
        else if (song[songcount].getNotes().equals(k.getNote()))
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
        piano();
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
            int y = (13*((Greenfoot.getRandomNumber(10))+1));
            if (y>0)
                y-=1;
            else y=0;
            if (y==64||y==77)
                y=73;
            song[i] = new Notes(notes[i]);
            addObject(song[i], 350+i*100, y);
        }
    }

    public void piano()
    {
        Counter counter1 = new Counter("Cash: ");
        addObject(counter1, 1100, 750-20);
        for (int i=0; i<wkey.length; i++)
        {
            Keys k = new Keys("white", wkey[i], wsnd[i], wnote[i], counter1); 
            addObject(k, 309+i*(63+31), 170+400);
        }
        for (int i=0; i<blkey.length; i++)
        {
            if (blkey[i] != null)
            {
                Keys k = new Keys("black", blkey[i], blsnd[i], blnote[i], counter1); 
                addObject(k, 349+i*(63+31), 400);
            }
        }
    }
}
