import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

public class BLevel3 extends World
{
    public BLevel3()
    {    
        super(1200, 800, 1); 
        GreenfootImage image = getBackground();  
        image.scale(1600, 1000);
        setBackground(image);
        prepare();
    }
    private void prepare()
    {
        Menu menu = new Menu();
        addObject(menu, 50, 50);
        Instrument in = new Instrument();
        addObject(in, 872, 409+30);
        Counter counter2 = new Counter("Joy: ");
        addObject(counter2, 300-100, 80);
        Character c = new Character(counter2);
        addObject(c, 291, 515);
        Storybox s = new Storybox();
        addObject(s, 641, 119);
        Label l = new Label("Hi, my name is Cliff!", 30);
        addObject(l, 474, 302);
    }
}
