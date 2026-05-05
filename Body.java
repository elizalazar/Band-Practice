import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Body here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Body extends Actor
{
    /**
     * Act - do whatever the Body wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    public void act()
    {
        int level = getWorld().toString().charAt(0)-'0';
        switch(level)
        {
            case 23:getImage().scale(640,1428); break;
            case 18:getImage().scale(416,1428);break;
        }
    }
}
