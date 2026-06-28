/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package onthi3;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Comparator;

/**
 *
 * @author admin
 */
public class DrinkManagement {

    List<Drink> list = new ArrayList<>();

    public List<Drink> getList() {
        return list;
    }

    public void setList(List<Drink> list) {
        this.list = list;
    }

    public boolean addDrink(Drink d) {
       
            for (var item : list) {
                if (item.getId().equals(d.getId())) {
                    item.setQuantity(item.getQuantity() + d.getQuantity());
                    return true;
                }
            }
            list.add(d);
            return true;
        

    }

    public Drink getDrinkById(String id) {
        return list.stream().filter(x -> x.getId().equals(id)).findFirst().orElse(null);
    }

    public boolean deleteDrink(Drink d) {
        var item = getDrinkById(d.getId());
        if (item == null) {
            return false;
        }
        if (d.getQuantity() > item.getQuantity()) {
            return false;
        }
        item.setQuantity(item.getQuantity() - d.getQuantity());
        return true;

    }

    public void update(Drink d) {
        var item = getDrinkById(d.getId());
        if (item != null) {
            item.setName(d.getName());
            item.setDonVi(d.getDonVi());
            item.setNhaSanXuat(d.getNhaSanXuat());
            item.setPrice(d.getPrice());
            item.setQuantity(d.getQuantity());
        }
    }

    public void ghiFile(String fileName) {
        File f = new File(fileName);
        try {
            FileWriter wr = new FileWriter(f);
            for (var i : list) {
                wr.write(
                        i.getId() + ","
                        + i.getName() + ","
                        + i.getDonVi() + ","
                        + i.getNhaSanXuat() + ","
                        + i.getPrice() + ","
                        + i.getQuantity()+"\n"
                );
            }
            wr.close();
        } catch (IOException ex) {
            throw new RuntimeException("Lỗi ghi file");
        }

    }

    public List<Drink> docFile(String fileName) {
        List<Drink> ds = new ArrayList<>();
        try {
            BufferedReader r = new BufferedReader(new FileReader(fileName));
            String line;
            try {
                while ((line = r.readLine()) != null) {
                    String[] arr = line.split(",");
                    ds.add(new Drink(arr[0], arr[1], arr[2], arr[3], Integer.parseInt(arr[4]), Integer.parseInt(arr[5])));
                }
            } catch (IOException ex) {
                throw new RuntimeException("Lỗi đọc file");
            }
        } catch (FileNotFoundException ex) {
            throw new RuntimeException("Lỗi không tìm thấy file");
        }
        return ds;
    }

    public Drink getMax() {

        return list.stream().max(Comparator.comparing(Drink::getPrice)).orElse(null);
    }

    public List<Drink> getDanhSachLonNhat() {
        var max = list.stream().mapToInt(Drink::getPrice).max().orElse(0);
        return list.stream().filter(x -> x.getPrice() == max).toList();
    }

    public void sapXepTheoDonVi() {
        list.sort(Comparator.comparing(Drink::getDonVi).thenComparing(Drink::getPrice));
    }

    public void sapXepTheoTen() {
        list.sort(Comparator.comparing(Drink::getName).reversed());
    }

    public List<Drink> search(String keyword) {
        List<Drink> listSearch = new ArrayList<>();
        for (var i : list) {
            if (i.getName().contains(keyword)) {
                listSearch.add(i);
            }
        }
        return listSearch;
    }
}
