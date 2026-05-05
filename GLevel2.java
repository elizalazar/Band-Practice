import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

public class GLevel2 extends World
{
    public GLevel2()
    {    
        super(1200, 800, 1); 
        GreenfootImage image = getBackground();  
        image.scale(2400, 1600);
        setBackground(image);
        prepare();
    }
    private void prepare()
    {
        Menu menu = new Menu();
        addObject(menu, 50, 50);
        Instrument in = new Instrument();
        addObject(in, 784+100, 460);
        Counter counter2 = new Counter("Joy: ");
        addObject(counter2, 300-100, 80);
        Character c = new Character(counter2);
        addObject(c, 270, 509);
        Storybox s = new Storybox();
        addObject(s, 641, 119);
        Label l = new Label("Hi, my name is Jimi!", 30);
        addObject(l, 478, 559);
    }
}
