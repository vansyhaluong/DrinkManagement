/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package onthi3;

import java.util.Objects;

/**
 *
 * @author admin
 */
public class Drink {
    private String id,name,donVi,nhaSanXuat;
    private int price,quantity;

    public Drink(String id, String name, String donVi, String nhaSanXuat, int price,int quantity) {
        this.id = id;
        this.name = name;
        this.donVi = donVi;
        this.nhaSanXuat = nhaSanXuat;
        this.price = price;
        this.quantity=quantity;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDonVi() {
        return donVi;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
    

    public void setDonVi(String donVi) {
        this.donVi = donVi;
    }

    public String getNhaSanXuat() {
        return nhaSanXuat;
    }

    public void setNhaSanXuat(String nhaSanXuat) {
        this.nhaSanXuat = nhaSanXuat;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "Drink{" + "id=" + id + ", name=" + name + ", donVi=" + donVi + ", nhaSanXuat=" + nhaSanXuat + ", price=" + price + ", quantity=" + quantity + '}';
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 83 * hash + Objects.hashCode(this.id);
        hash = 83 * hash + Objects.hashCode(this.name);
        hash = 83 * hash + Objects.hashCode(this.donVi);
        hash = 83 * hash + Objects.hashCode(this.nhaSanXuat);
        hash = 83 * hash + this.price;
        hash = 83 * hash + this.quantity;
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Drink other = (Drink) obj;
        if (this.price != other.price) {
            return false;
        }
        if (this.quantity != other.quantity) {
            return false;
        }
        if (!Objects.equals(this.id, other.id)) {
            return false;
        }
        if (!Objects.equals(this.name, other.name)) {
            return false;
        }
        if (!Objects.equals(this.donVi, other.donVi)) {
            return false;
        }
        return Objects.equals(this.nhaSanXuat, other.nhaSanXuat);
    }

    
    
    
}
