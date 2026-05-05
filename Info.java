import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Info here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Info extends World
{
    public Info()
    {    
        super(1200, 800, 1); 
        GreenfootImage image = getBackground();  
        image.scale(1400, 800);
        setBackground(image);
        prepare();
    }
    
    private void prepare()
    {
        Label cred1 = new Label("Special thanks to", 80);
        Label cred2 = new Label("anagapesis (Mikey)", 100);
        Label cred5 = new Label("& Marcus Wolsey", 100);
        Label cred3 = new Label("for your help with some of", 50);
        Label cred4 = new Label("the storyline, band mechanics, and bass help!", 50);
        addObject(cred1,566+15,54);
        addObject(cred2,567+15,119);
        addObject(cred5,573+10,220);
        addObject(cred3,568+15,295);
        addObject(cred4,576+10,345);
        Label info1 = new Label("Disclaimer: The sounds may be", 50);
        Label info2 = new Label("slightly delayed/weird due to my", 50);
        Label info3 = new Label("limited resources!", 50);
        addObject(info1,595,447);
        addObject(info2,418,494);
        addObject(info3,897,494);
        Label ps1 = new Label("PS: Click instruments/characters/text to interact.", 40);
        addObject(ps1,642-15,596);
        Label ps2 = new Label("If you play the wrong note, please continue to play the next one.", 40);
        addObject(ps2,610,633);
        Label ps3 = new Label("After you play the 5th note, you'll need to play any additional note to continue.", 40);
        addObject(ps3,610,633+32);
        Label ps4 = new Label("Your joy and cash rewards do not transfer over!", 40);
        addObject(ps4,610,633+32+32);
        Button button = new Button("Start");
        addObject(button,599,738);
    }
}
