
package modell;


public class HarcosVarazsloModell {
    private String gomb1Szoveg;
    private String gomb2Szoveg;

    public HarcosVarazsloModell() {
        gomb1Szoveg = "H";
        gomb2Szoveg = "V";
    }

    public String getGomb1Szoveg() {
        return gomb1Szoveg;
    }

    public String getGomb2Szoveg() {
        return gomb2Szoveg;
    }

    public void csere() {
        
        String temp = gomb1Szoveg;
        gomb1Szoveg = gomb2Szoveg;
        gomb2Szoveg = temp;
    }
}
