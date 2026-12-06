package ru.fastdelivery.domain.common.volume;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;

class VolumeTest {

    @ParameterizedTest(name = "Корректное добавление дополнительного объема")
    @CsvSource({"10000, 5000, 15000", "29778, 222, 30000"})
    void whenAddVolume_thenCorrectAnswer(BigDecimal a, BigDecimal b, BigDecimal c) {
        Volume volumeInit = new Volume(a);
        Volume volumeSum = volumeInit.add(new Volume(b));

        assertThat(volumeSum).isEqualTo(new Volume(c));

    }
}