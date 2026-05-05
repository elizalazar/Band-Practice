import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

public class Button extends Label
{
    private String name;
    public Button (String str)
    {
        super(str, 40);
        name = str;
    }

    public void act()
    {
        int level = getWorld().toString().charAt(6)-'0';
        if (Greenfoot.mouseClicked(this))
        {
            if (name == "Start")
            {
                Greenfoot.setWorld(new KLevel1());
            }
            if (name == "Instructions")
            {
                Greenfoot.setWorld(new Info());
            }
            if (name == "Restart")
            {
                switch(level){
                    case 1: Greenfoot.setWorld(new KLevel1()); break;
                    case 2:  Greenfoot.setWorld(new GLevel2()); break;
                    case 3: Greenfoot.setWorld(new BLevel3()); break;
                    case 57:Rcheck();break;
                }
            }
            if (name == "Skip")
            {
                switch(level){
                    case 1:  Greenfoot.setWorld(new GLevel2()); break;
                    case 2: Greenfoot.setWorld(new BLevel3()); break;
                    case 3: Greenfoot.setWorld(new End2()); break;
                    case 57: Scheck(); break;
                }
            }
            if (name == "Exit")
            {
                Greenfoot.setWorld(new Startt());
            }
            if (name == "Nevermind!")
            {
                getWorld().removeObjects(getWorld().getObjects(Button.class));
            }
        }
    }

    private void Scheck()
    {
        int l = getWorld().toString().charAt(0)-'0';
        switch(l){
            case 27:Greenfoot.setWorld(new GPlaytime()); break;
            case 23:Greenfoot.setWorld(new BPlaytime()); break;
            case 18:Greenfoot.setWorld(new End1()); break;
        }
    }

    private void Rcheck()
    {
        int l = getWorld().toString().charAt(0)-'0';
        switch(l){
            case 27:Greenfoot.setWorld(new KPlaytime()); break;
            case 23:Greenfoot.setWorld(new GPlaytime()); break;
            case 18:Greenfoot.setWorld(new BPlaytime()); break;
        }
    }
}
