import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

public class Startt extends World
{
    public Startt()
    {    
        super(1200, 800, 1); 
        prepare();
        setPaintOrder(Label.class, Decor.class);
    }
    
    private void prepare()
    {
        Label label = new Label("Band Practice", 200);
        addObject(label,568,183);
        Label label2 = new Label("By: Eliza Lazar", 100);
        addObject(label2,325,304);
        Button button = new Button("Start");
        addObject(button,198,577);
         Button button2 = new Button("Instructions");
        addObject(button2,198,577+100+50);
        Instrument instrument = new Instrument();
        addObject(instrument,814,510);
        Decor decor = new Decor();
        addObject(decor,200,546);
    }
}
