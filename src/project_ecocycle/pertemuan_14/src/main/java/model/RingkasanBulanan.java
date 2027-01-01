package model;

import java.math.BigDecimal;
import java.time.YearMonth;

// Nilai setoran dalam satu bulan, menjadi satu batang pada grafik di Beranda
public record RingkasanBulanan(YearMonth bulan, BigDecimal totalNilai) {
}
