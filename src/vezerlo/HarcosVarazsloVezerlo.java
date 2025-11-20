
package vezerlo;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import modell.HarcosVarazsloModell;
import nezet.HarcosVarazsloNezet;

public class HarcosVarazsloVezerlo {
    private HarcosVarazsloModell modell;
    private HarcosVarazsloNezet nezet;

    public HarcosVarazsloVezerlo(HarcosVarazsloModell modell, HarcosVarazsloNezet nezet) {
        this.modell = modell;
        this.nezet = nezet;

        
        ActionListener csereListener = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                modell.csere();
                nezet.frissitGombok(modell.getGomb1Szoveg(), modell.getGomb2Szoveg());
            }
        };

        nezet.addHarcosListener(csereListener);
        nezet.addVarazsloListener(csereListener);
    }

    public void start() {
        nezet.setVisible(true);
    }

    public static void main(String[] args) {
        HarcosVarazsloModell modell = new HarcosVarazsloModell();
        HarcosVarazsloNezet nezet = new HarcosVarazsloNezet();
        HarcosVarazsloVezerlo vez = new HarcosVarazsloVezerlo(modell, nezet);
        vez.start();
    }
}
