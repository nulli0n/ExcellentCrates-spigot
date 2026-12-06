package su.nightexpress.engine1.data;

import org.jspecify.annotations.NullMarked;

@NullMarked
public interface OwnableData<P, K> {

    P getParentId();

    K getKey();
}
