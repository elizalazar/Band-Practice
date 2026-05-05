import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

public class Decor extends Actor
{
    public void act()
    {
        int level = getWorld().toString().charAt(0)-'0';
        switch(level){
            case 35: setImage("start.png");
            if (Greenfoot.mouseClicked(this))
                    Greenfoot.setWorld(new KLevel1());
                break;
            case 21: setImage("end.png");getImage().scale(300,300);
            if (Greenfoot.mouseClicked(this))
                    Greenfoot.setWorld(new Startt());
                break;
        }
    }
}
