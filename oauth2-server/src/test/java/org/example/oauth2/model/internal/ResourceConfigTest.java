package org.example.oauth2.model.internal;

import org.example.oauth2.TestApplication;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.Optional;
import org.springframework.boot.test.context.SpringBootTest;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.hasSize;

@SpringBootTest(classes = TestApplication.class)
public class ResourceConfigTest {

    @Autowired
    private ResourceConfig config;

    @Test
    public void shouldLoadProperties() throws Exception {
        // TODO: remove this getter if possible
        assertThat(config.getResources(), hasSize(4));
    }

    @Test
    public void shouldFindByPath() throws Exception {
        assertThat(config.findTarget("/go/mypath").get().getTarget(), is("mytarget"));
    }

    @Test
    public void shouldReturnNullIfNoMatch() throws Exception {
        assertThat(config.findTarget("invalid").isPresent(), is(false));
    }

    @Test
    public void shouldFindResourceWithVariable() throws Exception {
        final Optional<ResourcePathConfig> target = config.findTarget("/go/myusername/todos");
        assertThat(target.get().getTarget(), is("http://localhost:8080/todos/{username}/todos"));
        assertThat(target.get().getRequiredScope(), is("todos:read"));
    }

}