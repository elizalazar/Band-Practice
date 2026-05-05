import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

public class Character extends Actor
{
    private Counter score;
    private int conv=-1;
    public Character(Counter c)
    {
        score=c;
    }

    public void act()
    {
        int level = getWorld().toString().charAt(6)-'0';
        switch(level){ 
            case 1: setImage("pplayer.png"); 
                getImage().scale(300,300);break;
            case 2: setImage("bplayer.png");
                getImage().scale(500,500);break;
            case 3: setImage("gplayer.png");
                getImage().scale(500,500);break;
            case 4: setImage("dplayer.png");
                getImage().scale(300,300);break;
        }
        if (Greenfoot.mouseClicked(this))
        {
            conv=Greenfoot.getRandomNumber(5)+1;
            score.setValue(score.getValue()+conv);
            if (isTouching(Label.class))
                removeTouching(Label.class);
            talk();
        }
    }

    public void getScore()
    {
        score.getValue();
    }

    private void talk()
    {
        if (conv==1)
        {
            Label l = new Label("Ready to practice?", 40);
            getWorld().addObject(l, 410, 360);
        }
        if (conv==2)
        {
            Label l = new Label("Thanks for the encouragement :D", 40);
            getWorld().addObject(l, 410, 360);
        }
        if (conv==3)
        {
            Label l = new Label("We're sounding really good!", 40);
            getWorld().addObject(l, 410, 360);
        }
        if (conv==4)
        {
            Label l = new Label("I'm having so much fun!!", 40);
            getWorld().addObject(l, 410, 360);
        }
        if (conv==5)
        {
            Label l = new Label("WOOOOO", 40);
            getWorld().addObject(l, 410, 360);
        }
    }
}