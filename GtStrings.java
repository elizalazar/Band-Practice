import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

public class GtStrings extends Actor
{
    private GreenfootSound sound;
    private GreenfootImage upImg, dnImg;
    private String bind;
    private String note;
    private boolean keydown = false;
    private Counter cash;
    public GtStrings(String kb, String snd, String n, Counter h) 
    {
        upImg = new GreenfootImage("gstrup.png");
        dnImg = new GreenfootImage("bstrdn.png");
        setImage(upImg);
        sound = new GreenfootSound(snd+".wav");
        bind = kb;
        note = n;
        cash=h;
    }

    public void act()
    {
        getImage().scale(600,900);
        setRotation(90);
        Label l = new Label(note, 45);
        getWorld().addObject(l, getX()+10, getY()+20);
        Label j = new Label(bind, 30);
        getWorld().addObject(j, getX()+10, getY()+50);
        if (!keydown && Greenfoot.isKeyDown(bind))
        {
            keydown=true;
            sound.play();
            setImage(dnImg);
            correctCheck();
        }
        if (keydown && !Greenfoot.isKeyDown(bind))
        {
            keydown=false;
            sound.stop();
            setImage(upImg);
        }
    }

    public String getNote()
    {
        return note;
    }

    public void correctCheck()
    {
        if (((GPlaytime)getWorld()).checkSong(this))
            cash.setValue(cash.getValue()+10);
        else
            cash.setValue(cash.getValue()-5);
    }
}