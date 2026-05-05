import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

public class Instrument extends Actor
{
    public void act()
    {
        setImage("guitar.png");
        int level = getWorld().toString().charAt(6)-'0';
        switch(level){
            case 1: setImage("piano.png"); getImage().scale(450,200);  
                if (Greenfoot.mouseClicked(this))
                    Greenfoot.setWorld(new KPlaytime());
                break;
            case 2: setImage("guitar.png");
                if (Greenfoot.mouseClicked(this))
                    Greenfoot.setWorld(new GPlaytime());
                break;
            case 3: setImage("bass.png");
                if (Greenfoot.mouseClicked(this))
                    Greenfoot.setWorld(new BPlaytime());
                break;
        }
    }
}
