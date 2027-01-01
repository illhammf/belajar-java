package model;

import java.math.BigDecimal;

// Ringkasan saldo satu nasabah: saldo = totalSetoran - totalPenarikan
public record RincianSaldo(
        BigDecimal totalSetoran,
        BigDecimal totalPenarikan,
        BigDecimal saldo) {
}
