/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package onthi3;

/**
 *
 * @author admin
 */
public class Onthi3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        DrinkManagement model=new DrinkManagement();
        Drink d1=new Drink("drink001","pepsi","lon","mỹ",10000, 50);
        Drink d2=new Drink("drink002","coca cola","ca","mỹ",15000, 20);
        Drink d3=new Drink("drink003","coca cola","ca","mỹ",12000, 20);
        model.addDrink(d1);
        model.addDrink(d2);
        model.addDrink(d3);
        View view=new View();
        new Controller(model, view);
        view.setVisible(true);
    }
    
}
