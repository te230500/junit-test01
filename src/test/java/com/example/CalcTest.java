package com.example;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import org.junit.jupiter.api.AfterAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

public class CalcTest {
    static Calc calc = null;
    @BeforeAll
    static void テスト前処理() {
        calc = new Calc();
    }
    @Test
    public void addテスト_正常() {
        assertEquals(calc.add(1, 3), 4);
        assertThat(calc.add(1, 3))
        .as("加算結果の確認")
        .isEqualTo(4);
    }
    @Test
    public void subテスト_正常() {
        assertEquals(calc.sub(10, 3), 7);
        assertThat(calc.sub(10, 3))
        .as("減算結果の確認")
        .isEqualTo(7);
    }

    @Test
    public void divテスト_正常() {
        assertEquals(calc.div(10, 2), 5);
        assertThat(calc.div(10, 2))
        .as("除算結果の確認")
        .isEqualTo(5);
    }

    @Test
    public void divテスト_異常_0除算() {
        assertThatThrownBy(() -> calc.div(10, 0))
        .isInstanceOf(ArithmeticException.class)
        .hasMessageContaining("by zero");
    }

    @Test
    public void mulテスト_正常() {
        assertEquals(calc.mul(10, 3), 30);
        assertThat(calc.mul(10, 3))
        .as("乗算結果の確認")
        .isEqualTo(30);
    }
    @AfterAll
    static void テスト後処理() {
        calc = null;
    }
}
