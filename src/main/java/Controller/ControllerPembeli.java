package Controller;

import Koneksi.koneksi;
import Model.ModelPembeli;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class ControllerPembeli {

    Connection cn = koneksi.getConnection();

    public void tambah(ModelPembeli pembeli) {

        try {
            String sql = "INSERT INTO pembeli (nama, nomor_telp) VALUES('"
                    + pembeli.getNama() + "','"
                    + pembeli.getNomor_telp() + "')";

            cn.createStatement().executeUpdate(sql);

            JOptionPane.showMessageDialog(null,
                    "Data pembeli berhasil ditambahkan");

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void edit(ModelPembeli pembeli) {

        try {
            String sql = "UPDATE pembeli SET "
                    + "nama='" + pembeli.getNama() + "', "
                    + "nomor_telp='" + pembeli.getNomor_telp() + "' "
                    + "WHERE id_pembeli='" + pembeli.getId_pembeli() + "'";

            cn.createStatement().executeUpdate(sql);

            JOptionPane.showMessageDialog(null,
                    "Data pembeli berhasil diubah");

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void hapus(int id_pembeli) {

        try {
            String sql = "DELETE FROM pembeli WHERE id_pembeli='" + id_pembeli + "'";
            cn.createStatement().executeUpdate(sql);

            JOptionPane.showMessageDialog(null,
                    "Data pembeli berhasil dihapus");

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void tampil(DefaultTableModel model) {

        model.setRowCount(0);

        try {
            String sql = "SELECT * FROM pembeli";
            ResultSet rs = cn.createStatement().executeQuery(sql);

            while (rs.next()) {
                Object[] data = {
                    rs.getInt("id_pembeli"),
                    rs.getString("nama"),
                    rs.getString("nomor_telp")
                };
                model.addRow(data);
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
}