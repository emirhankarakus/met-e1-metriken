package de.bht.met;

public class BestellService {

    public String pruefeBestellung(
            int alter,
            double warenkorb,
            boolean premium,
            boolean ausland,
            int artikelAnzahl,
            boolean zahlungOk) {

        String ergebnis;

        if (alter < 18) {
            ergebnis = "abgelehnt: Alter";
        } else if (warenkorb <= 0) {
            ergebnis = "abgelehnt: Warenkorb";
        } else if (!zahlungOk) {
            ergebnis = "abgelehnt: Zahlung";
        } else {
            if (premium || warenkorb >= 100) {
                if (ausland) {
                    ergebnis = "manuelle Pruefung";
                } else {
                    ergebnis = "freigegeben";
                }
            } else if (artikelAnzahl > 5 && !ausland) {
                ergebnis = "freigegeben mit Rabatt";
            } else if (ausland) {
                if (warenkorb > 50) {
                    ergebnis = "Rueckfrage wegen Versand";
                } else {
                    ergebnis = "abgelehnt: Mindestwert";
                }
            } else {
                ergebnis = "freigegeben";
            }
        }

        return ergebnis;
    }
}
