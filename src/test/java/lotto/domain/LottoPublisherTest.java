package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomUniqueNumbersInRangeTest;
import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;

class LottoPublisherTest {
    @DisplayName("로또를 발행할 수 있다.")
    @Test
    void 로또_발행_테스트() {
        assertRandomUniqueNumbersInRangeTest(
                () -> {
                    Lotto lotto = LottoPublisher.publish();
                    
                    assertThat(lotto.getNumbers().size()).isEqualTo(6);
                    assertThat(lotto.getNumbers().get(0)).isEqualTo(5);
                },
                List.of(6, 5, 7, 13, 21, 35)
        );
    }
}