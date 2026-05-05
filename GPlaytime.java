import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

public class GPlaytime extends World
{
    private String [] gsnd = {"gElow", "gA","gD","gG","gB","gEhigh"};
    private String [] gkey = {"i", "o", "p", "[", "]", "\\"};
    private String [] gnote = {"E", "A", "D", "G", "B", "E"};
    private String [] notes = {"F", "A", "C", "E", "E", "G", "B", "D", "F"};
    private Notes [] song = new Notes[5];
    private int songcount = -1;
    public GPlaytime()
    {    
        super(1200, 800, 1); 
        prepare();
    }

    public boolean checkSong(GtStrings k)
    {
        songcount++;
        if (songcount>=5)
        {
            Greenfoot.setWorld(new BLevel3());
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
        Body guit = new Body();
        addObject(guit, 645, 700);
        guitar();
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
            if (y==64||y==77)
                y=73;
            song[i] = new Notes(notes[i]);
            addObject(song[i], 350+i*100, y);
            if (y==38||y==103||y==0)
            {
                removeObject(song[i]);
                addObject(song[i], 350+i*100, 90);
            }
        }
    }

    public void guitar()
    {
        Counter counter1 = new Counter("Cash: ");
        addObject(counter1, 1100, 750-20);
        for (int i=0; i<gkey.length; i++)
        {
            GtStrings s = new GtStrings(gkey[i], gsnd[i], gnote[i], counter1);
            addObject(s, 459+i*(60), 170+400);
        }
    }
}
