package fpoly;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.*;
import static org.junit.jupiter.api.Assertions.*;

class ChuoiTienIchTest {
    private final ChuoiTienIch chuoi = new ChuoiTienIch();

    @Test
    void daoNguocBaKyTu() {
        assertEquals("cba", chuoi.daoNguoc("abc"));
    }

    @ParameterizedTest(name = "Doi xung: {0}")
    @ValueSource(strings = {"aba", "Level", "radar", "x"})
    void doiXungKhongPhanBietHoaThuong(String s) {
        assertTrue(chuoi.laDoiXung(s));
    }

    @ParameterizedTest(name = "demNguyenAm({0}) = {1}")
    @CsvSource({"java, 2", "fpoly, 2", "xyz, 1", "bcd, 0"})
    void demCaChuY(String s, int expected) {
        assertEquals(expected, chuoi.demNguyenAm(s));
    }
}
