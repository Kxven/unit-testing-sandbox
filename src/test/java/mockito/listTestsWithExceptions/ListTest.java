package mockito.listTestsWithExceptions;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class ListTest {

    @Test
    @DisplayName("")
    void testMocckingList_When_GetIsCalledWithArgumentMatcher_ShouldReturnErudio() {

        var list = mock(List.class);
        when(list.get(anyInt())).thenThrow(new RuntimeException("Foo bar"));

        assertThrows(RuntimeException.class,
                () -> {
                    list.get(anyInt());
                }, () -> "Should have throw  an RunTimeException");
    }

}
