package id.my.keuangan.app;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class MainApp extends Application {
    @Override
    public void start(Stage stage) {
        Label judul = new Label("💰 Sistem Manajemen Keuangan Pribadi");
        judul.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        Label saldo = new Label("Saldo: Rp 0");
        saldo.setStyle("-fx-font-size: 14px;");

        Button btnTambah = new Button("+ Tambah Transaksi");
        Button btnLihat = new Button("📋 Lihat Semua");

        VBox root = new VBox(15, judul, saldo, btnTambah, btnLihat);
        root.setStyle("-fx-padding: 20;");

        stage.setTitle("Manajemen Keuangan Pribadi");
        stage.setScene(new Scene(root, 600, 400));
        stage.show();
    }
    public static void main(String[] args) { launch(); }
}