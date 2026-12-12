// Item Spawn Points by xerozcheez
import java.io.*;
public class itemspawnpoints 
{
public int spawntimer = 0;

public void LoadItems()
{
for (int i = 0; i <= 5000; i++){
if(spawntimer <= 1)
{
ItemHandler.addItem(2414, 3118, 9848, 0, 1, -1); // Zammy Cape
ItemHandler.addItem(2412, 3119, 9848, 0,1, -1); // Sara Cape
ItemHandler.addItem(2413, 3120, 9848, 0,1, -1); // Guthix Cape
    ItemHandler.addItem(1925, 1943, 4956, 0,1, -1); // bucket at blast
    ItemHandler.addItem(2347, 1952, 4974, 0,1, -1); // hammer at blast
    ItemHandler.addItem(952, 1951, 4964, 0,1, -1); // spade at blast
//ItemHandler.addItem(995, 2507, 3379, 0,50000000, -1); //Nets's Moderator Island 50m Drop
    ItemHandler.addItem(995, 3268, 3352,0,500000, -1); // Zammy Cape
    ItemHandler.addItem(995, 3266, 3352, 0,500000, -1); // Sara Cape
    spawntimer = 100;
}
}
}

public void process()
{
LoadItems();
spawntimer -= 1;
}
}