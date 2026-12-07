package com.enset;

import com.enset.entity.Colis;
import com.enset.entity.Expedition;
import com.enset.entity.Site;
import com.enset.entity.Trancon;
import com.enset.entity.enumeration.TypeSite;
import com.enset.observer.InfoClient;
import com.enset.observer.Observer;
import com.enset.observer.TableauDeBoard;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Trancon trancon = new Trancon(90,
                new Site("site1", "Marrakech", TypeSite.DEPOT),
                new Site("site2", "Kenitra", TypeSite.CENTRE_TRIE));
        Trancon trancon1 =  new Trancon(80,
                new Site("site1", "Kenitra", TypeSite.CENTRE_TRIE),
                new Site("site2", "CasaBlanca", TypeSite.POINT_RELAIS));

        Expedition expedition = new Expedition("ex1", new Colis("colis1", 200));
        expedition.addTrancon(trancon);
        expedition.addTrancon(trancon1);
        trancon.setExpedition(expedition);
        trancon1.setExpedition(expedition);

        Observer observer = new InfoClient();
        expedition.addObserver(observer);
        expedition.expedier();
    }
}