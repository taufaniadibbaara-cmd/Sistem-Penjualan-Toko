package Controller;

import Koneksi.koneksi;
import Model.ModelTransaksi;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class ControllerTransaksi {

    Connection cn = koneksi.getConnection();

    public void tambah(ModelTransaksi transaksi) {

        try {
            String sql = "INSERT INTO transaksi (id_pembeli,id_produk,jumlah) VALUES('"
                    + transaksi.getId_pembeli() + "','"
                    + transaksi.getId_produk() + "','"
                    + transaksi.getJumlah() + "')";

            cn.createStatement().executeUpdate(sql);

            JOptionPane.showMessageDialog(null,
                    "Data transaksi berhasil ditambahkan");

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void edit(ModelTransaksi transaksi) {

        try {
            String sql = "UPDATE transaksi SET "
                    + "id_pembeli='" + transaksi.getId_pembeli() + "', "
                    + "id_produk='" + transaksi.getId_produk() + "', "
                    + "jumlah='" + transaksi.getJumlah() + "' "
                    + "WHERE id_transaksi='" + transaksi.getId_transaksi() + "'";

            cn.createStatement().executeUpdate(sql);

            JOptionPane.showMessageDialog(null,
                    "Data transaksi berhasil diubah");

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void hapus(int id_transaksi) {

        try {
            String sql = "DELETE FROM transaksi WHERE id_transaksi='" + id_transaksi + "'";
            cn.createStatement().executeUpdate(sql);

            JOptionPane.showMessageDialog(null,
                    "Data transaksi berhasil dihapus");

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void tampil(DefaultTableModel model) {

        model.setRowCount(0);

        try {
            String sql = "SELECT t.id_transaksi, "
                    + "p.nama AS nama_pembeli, "
                    + "pr.nama_produk, "
                    + "t.jumlah "
                    + "FROM transaksi t "
                    + "JOIN pembeli p ON t.id_pembeli = p.id_pembeli "
                    + "JOIN produk pr ON t.id_produk = pr.id_produk";

            ResultSet rs = cn.createStatement().executeQuery(sql);

            while (rs.next()) {
                Object[] data = {
                    rs.getInt("id_transaksi"),
                    rs.getString("nama_pembeli"),
                    rs.getString("nama_produk"),
                    rs.getInt("jumlah")
                };
                model.addRow(data);
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public ResultSet getAllPembeli() {
        try {
            String sql = "SELECT * FROM pembeli";
            return cn.createStatement().executeQuery(sql);
        } catch (SQLException e) {
            return null;
        }
    }

    public ResultSet getAllProduk() {
        try {
            String sql = "SELECT * FROM produk";
            return cn.createStatement().executeQuery(sql);
        } catch (SQLException e) {
            return null;
        }
    }
}