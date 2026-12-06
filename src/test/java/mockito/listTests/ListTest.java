package mockito.listTests;

import org.junit.jupiter.api.*;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.*;

public class ListTest {


    @Test
    @DisplayName("")
    void testMockingList_When_SizeIsCalled_ShouldReturn10() {

        List<?> list = mock(List.class);
        when(list.size()).thenReturn(10);

        assertEquals(10, list.size());
    }

    @Test
    @DisplayName("")
    void testMockingList_When_SizeIsCalled_ShouldReturnMultipleValues() {

        List<?> list = mock(List.class);
        when(list.size()).thenReturn(10).thenReturn(20).thenReturn(50);
        assertEquals(10, list.size());
        assertEquals(20, list.size());
        assertEquals(50, list.size());
    }
    @Test
    @DisplayName("")
    void testMockingList_When_GetIsCalled_ShouldReturnErudio() {

        var list = mock(List.class);
        when(list.get(0)).thenReturn("Erudio");
        assertEquals("Erudio", list.get(0));
        assertNull(list.get(1));

    }
    @Test
    @DisplayName("")
    void testMockingList_When_GetIsCalledWithArgumentMatcher_ShouldReturnErudio() {

        var list = mock(List.class);
        when(list.get(anyInt())).thenReturn("Erudio");
        assertEquals("Erudio", list.get(anyInt()));
    }

}
