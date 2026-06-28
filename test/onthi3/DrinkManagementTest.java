/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package onthi3;

import java.util.ArrayList;
import java.util.List;
import org.junit.AfterClass;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author admin
 */
public class DrinkManagementTest {
    
    public DrinkManagementTest() {
    }
    
    @AfterClass
    public static void tearDownClass() {
    }

    
    @Test
    public void testAddDrink() {
        System.out.println("addDrink");
        Drink d1=new Drink("drink001","pepsi","chai","mỹ",10000, 50);
        Drink d2=new Drink("drink001","coca cola","lon","mỹ",12000, 20);
        DrinkManagement instance = new DrinkManagement();
        instance.addDrink(d1);
        instance.addDrink(d2);
        assertEquals(70,instance.getList().get(0).getQuantity());
        
    }

    
    @Test
    public void testDeleteDrink() {
        System.out.println("deleteDrink");
        Drink d1=new Drink("drink001","pepsi","chai","mỹ",10000, 50);
        Drink d2=new Drink("drink001","coca cola","lon","mỹ",12000, 20);
        DrinkManagement instance = new DrinkManagement();
        instance.addDrink(d1);
        boolean expResult = false;
        boolean result = instance.deleteDrink(d2);
        assertEquals(30,instance.getList().get(0).getQuantity());
        
    }

    
    @Test
    public void testUpdate() {
        System.out.println("update");
        Drink d1=new Drink("drink001","pepsi","chai","mỹ",10000, 50);
        Drink d2=new Drink("drink001","coca cola","lon","mỹ",12000, 20);
        DrinkManagement instance = new DrinkManagement();
        instance.addDrink(d1);
        instance.update(d2);
        assertEquals("coca cola",instance.getList().get(0).getName());
    }

    
    

    
    @Test
    public void testDocFile() {
        System.out.println("docFile");
        String fileName = "danhsach_douong.txt";
        Drink d1=new Drink("drink001","pepsi","chai","mỹ",10000, 50);
        Drink d2=new Drink("drink001","coca cola","lon","mỹ",12000, 20);
        DrinkManagement instance = new DrinkManagement();
        instance.addDrink(d1);
        instance.addDrink(d2);
        instance.ghiFile(fileName);
        
        List<Drink> result = instance.docFile(fileName);
        assertEquals(instance.getList().toString(), result.toString());
        
    }

    
    @Test
    public void testGetMax() {
        System.out.println("getMax");
        Drink d1=new Drink("drink001","pepsi","chai","mỹ",10000, 50);
        Drink d2=new Drink("drink002","coca cola","lon","mỹ",12000, 20);
        DrinkManagement instance = new DrinkManagement();
        instance.addDrink(d1);
        instance.addDrink(d2);
        Drink expResult =d2;
        Drink result = instance.getMax();
        assertEquals(expResult, result);
      
    }

    
    @Test
    public void testGetDanhSachLonNhat() {
        System.out.println("getDanhSachLonNhat");
        Drink d1=new Drink("drink001","pepsi","chai","mỹ",10000, 50);
        Drink d2=new Drink("drink002","coca cola","lon","mỹ",12000, 20);
        Drink d3=new Drink("drink003","coca cola","lon","mỹ",12000, 20);
        DrinkManagement instance = new DrinkManagement();
        instance.addDrink(d1);
        instance.addDrink(d2);
        instance.addDrink(d3);
        List<Drink> expResult =new ArrayList<>();
        expResult.add(d2);
        expResult.add(d3);
        List<Drink> result = instance.getDanhSachLonNhat();
        assertEquals(expResult, result);
        
    }

    
    @Test
    public void testSapXepTheoDonVi() {
        System.out.println("sapXepTheoDonVi");
        DrinkManagement instance = new DrinkManagement();
        Drink d1=new Drink("drink001","pepsi","lon","mỹ",10000, 50);
        Drink d2=new Drink("drink002","coca cola","ca","mỹ",15000, 20);
        Drink d3=new Drink("drink003","coca cola","ca","mỹ",12000, 20);
        instance.addDrink(d1);
        instance.addDrink(d2);
        instance.addDrink(d3);
        instance.sapXepTheoDonVi();
        assertEquals("drink003",instance.getList().get(0).getId());
        assertEquals("drink001",instance.getList().get(2).getId());
    }

    
    @Test
    public void testSapXepTheoTen() {
        System.out.println("sapXepTheoTen");
        DrinkManagement instance = new DrinkManagement();
        instance.sapXepTheoTen();
        
    }

    
    @Test
    public void testSearch() {
        System.out.println("search");
        String keyword = "a";
        DrinkManagement instance = new DrinkManagement();
        Drink d1=new Drink("drink001","pepsi","lon","mỹ",10000, 50);
        Drink d2=new Drink("drink002","coca cola","ca","mỹ",15000, 20);
        Drink d3=new Drink("drink003","coca cola","ca","mỹ",12000, 20);
        instance.addDrink(d1);
        instance.addDrink(d2);
        instance.addDrink(d3);
        List<Drink> expResult = null;
        List<Drink> result = instance.search(keyword);
        assertEquals(2, result.size());
        
    }
    
}
