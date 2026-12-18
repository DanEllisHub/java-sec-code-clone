package org.test;

import org.joychou.controller.Rce;
import org.junit.Assert;
import org.junit.Test;

/**
 * Tests for the command allowlist in {@link Rce#processBuilder(String)}.
 */
public class RceTest {

    private final Rce rce = new Rce();

    @Test
    public void allowedCommandRuns() {
        String out = rce.processBuilder("uname");
        Assert.assertNotEquals("Command not allowed!", out);
    }

    @Test
    public void shellInjectionIsRejected() {
        Assert.assertEquals("Command not allowed!", rce.processBuilder("whoami; touch /tmp/pwned"));
        Assert.assertEquals("Command not allowed!", rce.processBuilder("whoami && id"));
        Assert.assertEquals("Command not allowed!", rce.processBuilder("$(id)"));
        Assert.assertEquals("Command not allowed!", rce.processBuilder("`id`"));
    }

    @Test
    public void arbitraryCommandIsRejected() {
        Assert.assertEquals("Command not allowed!", rce.processBuilder("cat /etc/passwd"));
        Assert.assertEquals("Command not allowed!", rce.processBuilder(""));
        Assert.assertEquals("Command not allowed!", rce.processBuilder(null));
    }
}
