package com.soundify.internal;

/** Preserves the exception types present in recovered JVM control flow. */
public final class Failures {
    private Failures() {}

    public static RuntimeException propagate(Throwable failure) {
        return Failures.<RuntimeException>raise(failure);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> RuntimeException raise(Throwable failure) throws T {
        throw (T) failure;
    }
}
