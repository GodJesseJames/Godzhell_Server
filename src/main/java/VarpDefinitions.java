import org.apache.commons.io.FileUtils;

import java.io.File;
import java.io.PrintWriter;

public class VarpDefinitions {

    public static final void unpackConfig() {
        try {
            stream = new stream(FileUtils.readFileToByteArray(new File("./Data/configs/varp.dat")));
            anInt700 = stream.readUnsignedWord();
            if (cache == null)
                cache = new VarpDefinitions[anInt700];
            for(int j = 0; j < anInt700; j++)
            {
                if (cache[j] == null)
                    cache[j] = new VarpDefinitions();
                cache[j].readValues(stream, j);
            }
            if (stream.currentOffset != stream.buffer.length) {
                System.out.println("Varp load mismatch");
            }
           // dumpAll();
            System.out.println("Successfully loaded: " + anInt700 + " Varps definitions.");
        } catch (Exception e) {
            System.err.println("An error has occurred whilst loading Varp definitions!");
            e.printStackTrace();
        }
    }

    public static VarpDefinitions get(int id) {
        return cache == null || id < 0 || id >= cache.length ? null : cache[id];
    }

    private void readValues(stream stream, int var3) {
        while(true) {
            int var4 = stream.readUnsignedByte();
            if(var4 == 0) {
                return;
            }

            if(var4 == 1) {
                this.anInt705 = stream.readUnsignedByte();
            } else if(var4 == 2) {
                this.anInt706 = stream.readUnsignedByte();
            } else if(var4 == 3) {
                this.aBoolean707 = true;
                anIntArray703[anInt702++] = var3;
            } else if(var4 == 4) {
                this.aBoolean708 = false;
            } else if(var4 == 5) {
                this.anInt709 = stream.readUnsignedWord();
            } else if(var4 == 6) {
                this.aBoolean710 = true;
            } else if(var4 == 7) {
                this.anInt711 = stream.readDWord();
            } else if(var4 == 8) {
                this.anInt712 = 1;
                this.aBoolean713 = true;
            } else if(var4 == 10) {
                this.aString704 = stream.readString();
            } else if(var4 == 11) {
                this.aBoolean713 = true;
            } else if(var4 == 12) {
                this.anInt714 = stream.readDWord();
            } else if(var4 == 13) {
                this.anInt712 = 2;
            } else {
                System.out.println("Error unrecognised config code: " + var4);
            }
        }
    }
    private static boolean aBoolean698 = true;
    private int anInt699 = -32357;
    public static int anInt700;
    public static VarpDefinitions[] cache;
    public static int anInt702;
    public static int[] anIntArray703;
    public String aString704;
    public int anInt705;
    public int anInt706;
    public boolean aBoolean707 = false;
    public boolean aBoolean708 = true;
    public int anInt709;
    public boolean aBoolean710 = false;
    public int anInt711;
    public int anInt712;
    public boolean aBoolean713 = false;
    public int anInt714 = -1;

    private static stream stream;


}
