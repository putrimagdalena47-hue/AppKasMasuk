CREATE DATABASE IF NOT EXISTS `db_kas` DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE `db_kas`;

DROP TABLE IF EXISTS `tb_transaksi`;

CREATE TABLE `tb_transaksi` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `tanggal` varchar(50) NOT NULL,
  `keterangan` varchar(100) NOT NULL,
  `tipe` varchar(50) NOT NULL,
  `nominal` double NOT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

INSERT INTO `tb_transaksi` (`tanggal`, `keterangan`, `tipe`, `nominal`) VALUES
('26-06-2026 22:00', 'Gaji Pokok', 'Kas Masuk', 100000000),
('26-06-2026 22:05', 'Beli Kopi', 'Kas Keluar', 50000);