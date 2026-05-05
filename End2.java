import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

public class End2 extends World
{
    public End2()
    {    
        super(1200, 800, 1); 
        GreenfootImage image = getBackground();  
        image.scale(1400, 920);
        setBackground(image);
        prepare();
    }

    private void prepare()
    {
        Decor decor = new Decor();
        addObject(decor,932,582);
        Label info = new Label("Fun Ending", 100);
        addObject(info, 625,93);
        Label detail1 = new Label("You created a band where you might have", 50);
        Label detail2 = new Label("not been famous, but you had fun! However, regardless", 50);
        Label detail3 = new Label("of your fame (# of Cash), did you create a caring", 50);
        Label detail4 = new Label("and supportive (Joy) environment?", 50);
        addObject(detail1, 625,193+50);
        addObject(detail2, 625,293);
        addObject(detail3, 625,393-50);
        addObject(detail4, 625,393);
        Pick coun1 = new Pick();
        Support coun2 = new Support();
        Pick coun3 = new Pick();
        addObject(coun1, 223,568);
        addObject(coun2, 383,557+100);
        addObject(coun3, 383+(383-223),568);
        Button button2 = new Button("Exit");
        addObject(button2,933,374+200);
    }
}
