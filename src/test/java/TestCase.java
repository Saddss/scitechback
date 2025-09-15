import com.aliyun.green20220302.models.TextModerationResponse;
import org.junit.jupiter.api.Test;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * @author shenhongcan
 * @date 2025/3/24
 */
//@SpringBootTest
public class TestCase {

    @Test
    public void T1(){
        List<List<LocalTime>> intervals = new ArrayList<>();
        LocalTime startTime = LocalTime.of(9, 0);
        LocalTime endTime = LocalTime.of(21, 0);
        while (startTime.isBefore(endTime)) {
            LocalTime nextTime = startTime.plusHours(1);
            List<LocalTime> tmp = new ArrayList<>();
            tmp.add(startTime);
            tmp.add(nextTime);
            intervals.add(tmp);
            startTime = nextTime;
        }
        intervals.forEach(System.out::println);
    }

}
