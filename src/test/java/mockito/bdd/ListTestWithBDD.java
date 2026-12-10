package mockito.bdd;

import org.junit.jupiter.api.*;
import org.hamcrest.MatcherAssert.*;
import java.util.List;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;
import static org.mockito.BDDMockito.*;
import static org.hamcrest.MatcherAssert.*;
import static org.hamcrest.Matchers.*;

public class ListTestWithBDD {

    @Test
    @DisplayName("")
    void testMockingList_When_SizeIsCalled_ShouldReturn10() {

        List<?> list = mock(List.class);
        given(list.size()).willReturn(10);

        assertThat(list.size(), is(10));
    }

    @Test
    @DisplayName("")
    void testMockingList_When_SizeIsCalled_ShouldReturnMultipleValues() {

        List<?> list = mock(List.class);
        given(list.size()).willReturn(10).willReturn(20).willReturn(50);
        assertThat(list.size(), is(10));
        assertThat(list.size(), is(20));
        assertThat(list.size(), is(50));
    }

    @Test
    @DisplayName("")
    void testMockingList_When_GetIsCalled_ShouldReturnErudio() {

        var list = mock(List.class);
        given(list.get(0)).willReturn("Erudio");
        //assertEquals("Erudio", list.get(0));
        //assertNull(list.get(1));
        assertThat(list.get(0), is("Erudio"));
        assertThat(list.get(1), nullValue());
    }

    @Test
    @DisplayName("")
    void testMockingList_When_GetIsCalledWithArgumentMatcher_ShouldReturnErudio() {

        var list = mock(List.class);
        given(list.get(anyInt())).willReturn("Erudio");
        assertThat(list.get(anyInt()), is("Erudio"));
    }

}
