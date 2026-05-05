import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

public class KLevel1 extends World
{
    
    public KLevel1()
    {
        super(1200, 800, 1); 
        prepare();
    }

    private void prepare()
    {
        Menu menu = new Menu();
        addObject(menu, 50, 50);
        Instrument in = new Instrument();
        addObject(in, 900, 500);
        Counter counter2 = new Counter("Joy: ");
        addObject(counter2, 300-100, 80);
        Character c = new Character(counter2);
        addObject(c, 400, 500);
        Storybox s = new Storybox();
        addObject(s, 641, 119);
        Label l = new Label("Hi, my name is Wolfgang!", 30);
        addObject(l, 394, 663);
    }
}
