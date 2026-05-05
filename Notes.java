import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)
import java.util.ArrayList;

public class Notes extends Actor
{
    public String notenote;
    private int count=-1;
    public Notes(String s)
    {
        notenote=s;
    }

    public void act()
    {
        getImage().scale(105,105);
        assign();
        Label l = new Label(notenote, 30);
        getWorld().addObject(l, getX()-10, getY()+28);
    }

    public String getNotes()
    {
        return notenote;
    }

    private void assign()
    {
        int y = getY();
        if (y==322||y==129 || y ==25)
        {
            notenote="D";
        }
        else if (y==309||y==116 || y ==12)
        {
            notenote="E";
        }
        else if (y==103 || y ==0)
        {
            notenote="F";
        }
        else if (y==90||y==270||y==283)
        {
            notenote="G";
        }
        else if (y==257||y==361||y==73)
        {
            notenote="A";
        }
        else if (y==51)
        {
            notenote="B";
        }
        else if (y==38)
        {
            notenote="C";
        }
    }
}
