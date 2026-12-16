package info.freelibrary.util;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/**
 * Tests for {@link MalformedUrlException}.
 */
public class MalformedUrlExceptionTest {

    /**
     * Tests that the exception keeps its message.
     */
    @Test
    public void testMessage() {
        final String message = "not a URL";

        assertEquals(message, new MalformedUrlException(message).getMessage());
    }
}
