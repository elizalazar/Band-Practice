import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Storybox here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Storybox extends Actor
{
    private int text=1;
    public void act()
    {
        imageset();
        getImage().scale(600,250); 
        if (Greenfoot.mouseClicked(this))
            text=2;
    }

    private void imageset()
    {
        int level = getWorld().toString().charAt(6)-'0';
        switch(level){ 
            case 1: if (text==1)
                {setImage("dayone1.png");
                    break;}
                else {setImage("dayone2.png");
                    break;}
            case 2: if (text==1)
                {setImage("daytwo1.png");
                    break;}
                else {setImage("daytwo2.png");
                    break;}
            case 3: if (text==1)
                {setImage("daythree1.png");
                    break;}
                else {setImage("daythree2.png");
                    break;}
        }
    }
}
