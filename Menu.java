import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

public class Menu extends Actor
{
    public void act()
    {
        getImage().scale(90,90);
        check();
    }

    private void check()
    {
        Button b2 = new Button ("Restart");
        Button b3 = new Button ("Skip");
        Button b4 = new Button ("Exit");
        Button b5 = new Button ("Nevermind!");
        if (Greenfoot.mouseClicked(this)||Greenfoot.isKeyDown("Escape"))
        {
            getWorld().addObject(b2, 300-100, 200);
            getWorld().addObject(b3, 300-100, 350);
            getWorld().addObject(b4, 300-100, 500); 
            getWorld().addObject(b5, 300-100, 650); 
        }
    }
}
