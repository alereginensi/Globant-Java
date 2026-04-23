package com.egg;

import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.spy;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.List;

class ApplicationTest {

    @Test
    void shouldAnswerWithTrue() {
        assertTrue(true);
    }
    @Test
    void createMockObject() {
        List<Integer> lista = mock(List.class);
        when(lista.size()).thenReturn(0);
        int num = lista.size();
        assertEquals(0, num);;
    }

    @Test
    void configureMockObject2() {
        List<Integer> lista = mock(List.class);
        when(lista.size()).thenReturn(2);
        int num = lista.size();
        assertEquals(2, num);;
    }

    @Test
    void verificarMetodo() {
        List<String> lista = mock(List.class);
        lista.add("pepe");
        ArgumentCaptor<String> argCaptor =
        ArgumentCaptor.forClass(String.class);
        verify(lista).add(argCaptor.capture());
        assertEquals("pepe", argCaptor.getValue());
    }

    @Test
    void crearObjetoEspia() {
        List<String> listaEspia = spy(new ArrayList<String>());
        listaEspia.add("pepe");
        verify(listaEspia).add("pepe");
        assertEquals(1, listaEspia.size());
        assertEquals("pepe", listaEspia.get(0));
    }
}
