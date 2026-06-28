/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package onthi3;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author admin
 */
public class Controller {

    private DrinkManagement model;
    private View view;

    public Controller(DrinkManagement model, View view) {
        this.model = model;
        this.view = view;
        loadData();
        view.getBtnThem().addActionListener(e -> them());
        view.getBtnSua().addActionListener(e -> sua());
        view.getTbDanhSach().addMouseListener(onTableClick());
        view.getBtnGhiFile().addActionListener(e->SaveFile());
        view.getBtnDocFile().addActionListener(e->ReadFile());
        view.getBtnSearch().addActionListener(e->search());
        view.getCbSapXep().addActionListener(e->sepXep());
    }

    public void loadTable(List<Drink> list) {
        DefaultTableModel model = (DefaultTableModel) view.getTbDanhSach().getModel();
        model.setRowCount(0);
        for (var i : list) {
            model.addRow(new Object[]{
                i.getId(),
                i.getName(),
                i.getDonVi(),
                i.getNhaSanXuat(),
                i.getPrice(),
                i.getQuantity()
            });
        }
        DefaultTableCellRenderer right = new DefaultTableCellRenderer();
        right.setHorizontalAlignment(SwingConstants.RIGHT);
        view.getTbDanhSach().getColumnModel().getColumn(5).setCellRenderer(right);
        view.getTbDanhSach().getColumnModel().getColumn(4).setCellRenderer(right);
    }

    public void loadData() {
        loadTable(model.getList());
    }

    public void showMessage(String text) {
        JOptionPane.showMessageDialog(view, text);
    }

    public void them() {
        String id = view.getTxtId().getText();
        String name = view.getTxtName().getText();
        String donvi = view.getTxtDonvi().getText();
        String nsx = view.getTxtNSX().getText();
        int price = Integer.parseInt(view.getTxtPrice().getText());
        int quantity = Integer.parseInt(view.getTxtQuantity().getText());

        var result = model.addDrink(new Drink(id, name, donvi, nsx, price, quantity));
        if (result) {
            showMessage("Thêm thành công");
            loadData();
        } else {
            showMessage("Thêm không thành công");
        }

    }

    public void sua() {
        String name = view.getTxtName().getText();
        String donvi = view.getTxtDonvi().getText();
        String nsx = view.getTxtNSX().getText();
        int price = Integer.parseInt(view.getTxtPrice().getText());
        int quantity = Integer.parseInt(view.getTxtQuantity().getText());
        int row = view.getTbDanhSach().getSelectedRow();
        if (row != -1) {
            var id = (String) view.getTbDanhSach().getValueAt(row, 0);
            model.update(new Drink(id, name, donvi, nsx, price, quantity));
            showMessage("Sửa thành công");
            loadData();
        }
    }

    public MouseAdapter onTableClick() {
        return new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int row = view.getTbDanhSach().getSelectedRow();
                if (row != -1) {
                    view.getTxtId().setText(view.getTbDanhSach().getValueAt(row, 0).toString());
                    view.getTxtName().setText(view.getTbDanhSach().getValueAt(row, 1).toString());
                    view.getTxtDonvi().setText(view.getTbDanhSach().getValueAt(row, 2).toString());
                    view.getTxtNSX().setText(view.getTbDanhSach().getValueAt(row, 3).toString());
                    view.getTxtPrice().setText(view.getTbDanhSach().getValueAt(row, 4).toString());
                    view.getTxtQuantity().setText(view.getTbDanhSach().getValueAt(row, 5).toString());
                }
            }
        };

    }

    public void SaveFile() {
        try {
            model.ghiFile("luong.txt");
            showMessage("Ghi file thành công");
        } catch (RuntimeException ex) {
            showMessage(ex.getMessage());
        }
    }

    public void ReadFile() {
        try {
            List<Drink> ds=model.docFile("luon.txt");
            showMessage("Đọc file thành công");
            loadTable(ds);
        } catch (RuntimeException ex) {
            showMessage(ex.getMessage());
        }
    }
    public void search(){
        var keyword=view.getTxtSearch().getText();
        var ds=model.search(keyword);
        loadTable(ds);
        if(view.getTbDanhSach().getRowCount()==0){
            showMessage("Không có tên đồ uống cần tìm");
        }
    }
    public void sepXep(){
        var choose=view.getCbSapXep().getSelectedItem().toString();
        if(choose.equalsIgnoreCase("theo đơn vị")){
            model.sapXepTheoDonVi();
            loadTable(model.getList());
        }
        else{
            model.sapXepTheoTen();
            loadTable(model.getList());
        }
        
    }
}
