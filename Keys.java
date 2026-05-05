import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

public class Keys extends Actor
{
    private GreenfootSound sound;
    private GreenfootImage upImg, dnImg;
    private String bind;
    private String note;
    private boolean keydown = false;
    private Counter cash;
    public Keys(String col, String kb, String snd, String n, Counter h)
    {
        upImg = new GreenfootImage(col+"-key.png");
        dnImg = new GreenfootImage(col+"-key-down.png");
        setImage(upImg);
        sound = new GreenfootSound(snd+".wav");
        bind = kb;
        note = n; 
        cash=h;
    }

    public void act()
    {
        getImage().scale(63+31,280+50);
        Label l = new Label(note, 45);
        getWorld().addObject(l, getX(), getY()+50);
        Label j = new Label(bind, 30);
        getWorld().addObject(j, getX(), getY()+120);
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
        if (((KPlaytime)getWorld()).checkSong(this)) 
            cash.setValue(cash.getValue()+10);
        else
            cash.setValue(cash.getValue()-5);
    }
}
