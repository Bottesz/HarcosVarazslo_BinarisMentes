
package main;

import modell.HarcosVarazsloModell;
import nezet.HarcosVarazsloNezet;
import vezerlo.HarcosVarazsloVezerlo;



public class HarcosVarazsloIndito {
    public static void main(String[] args) {
        HarcosVarazsloModell modell = new Modell();
        
        HarcosVarazsloNezet nezet = new Nezet();
        
        HarcosVarazsloVezerlo vezerlo = new Vezerlo(modell,nezet);
        
    }
}
