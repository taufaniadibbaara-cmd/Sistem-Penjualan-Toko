package Controller;

import Koneksi.koneksi;
import Model.ModelProduk;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class ControllerProduk {

    Connection cn = koneksi.getConnection();

    public void tambah(ModelProduk produk) {

        try {
            String sql = "INSERT INTO produk (nama_produk, harga) VALUES('"
                    + produk.getNama_produk() + "','"
                    + produk.getHarga() + "')";

            cn.createStatement().executeUpdate(sql);

            JOptionPane.showMessageDialog(null,
                    "Data produk berhasil ditambahkan");

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void edit(ModelProduk produk) {

        try {
            String sql = "UPDATE produk SET "
                    + "nama_produk='" + produk.getNama_produk() + "', "
                    + "harga='" + produk.getHarga() + "' "
                    + "WHERE id_produk='" + produk.getId_produk() + "'";

            cn.createStatement().executeUpdate(sql);

            JOptionPane.showMessageDialog(null,
                    "Data produk berhasil diubah");

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void hapus(int id_produk) {

        try {
            String sql = "DELETE FROM produk WHERE id_produk='" + id_produk + "'";
            cn.createStatement().executeUpdate(sql);

            JOptionPane.showMessageDialog(null,
                    "Data produk berhasil dihapus");

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void tampil(DefaultTableModel model) {

        model.setRowCount(0);

        try {
            String sql = "SELECT * FROM produk";
            ResultSet rs = cn.createStatement().executeQuery(sql);

            while (rs.next()) {
                Object[] data = {
                    rs.getInt("id_produk"),
                    rs.getString("nama_produk"),
                    rs.getDouble("harga")
                };
                model.addRow(data);
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
}