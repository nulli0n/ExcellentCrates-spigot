package su.nightexpress.engine1.action;

import org.jspecify.annotations.NullMarked;

@NullMarked
public enum CommonReason implements ActionReason {
    SUCCESS,
    FAILURE,
    NO_PERMISSION,
    ;
}