/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package tests.projets.agiles.hibernate1;

import entities.Machine;
import entities.Salle;
import services.MachineService;
import services.SalleService;
import java.util.Date;

/**
 *
 * @author hasna
 */
public class Hibernate1 {

    public static void main(String[] args) {
        System.out.println("Starting Hibernate Test Application...");
        
        try {
            SalleService salleService = new SalleService();
            MachineService machineService = new MachineService();
            
            // Création et insertion de salles
            System.out.println("Creating salles...");
            Salle salle1 = new Salle("A1");
            Salle salle2 = new Salle("B2");
            salleService.create(salle1);
            salleService.create(salle2);
            System.out.println("Salles created successfully!");
            
            // Création et insertion de machines
            System.out.println("Creating machines...");
            Machine machine1 = new Machine("M123", new Date(), salleService.findById(1));
            Machine machine2 = new Machine("M124", new Date(), salleService.findById(2));
            machineService.create(machine1);
            machineService.create(machine2);
            System.out.println("Machines created successfully!");
            
            // Affichage des salles et leurs machines
            System.out.println("\nSalles and their machines:");
            for(Salle salle : salleService.findAll()) {
                System.out.println("Salle: " + salle.getCode());
                if(salle.getMachines() != null) {
                    for(Machine machine : salle.getMachines()) {
                        System.out.println("  Machine: " + machine.getRef());
                    }
                } else {
                    System.out.println("  No machines found for this salle");
                }
            }
            
            // Utilisation de la méthode findBetweenDate
            @SuppressWarnings("deprecation")
            Date d1 = new Date(110, 0, 1); // 1er janvier 2010
            Date d2 = new Date(); // Date actuelle
            System.out.println("\nMachines achetées entre " + d1 + " et " + d2 + ":");
            for(Machine m : machineService.findBetweenDate(d1, d2)) {
                System.out.println(m.getRef() + " achetée le " + m.getDateAchat());
            }
            
            System.out.println("\nApplication completed successfully!");
            
        } catch (Exception e) {
            System.err.println("Error running application: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
