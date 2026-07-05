package com.github.tavi.shiftc.exceptions;

import java.io.IOException;

/** 
 * This exception may wrap an {@link IOException}, a {@link SecurityException}
 * or any other kind of exception that is thrown during 
 * serialization or deserialization process.
 */
public class SerializationException extends RuntimeException {

    /** Wraps another throwable for further back propagation. */
    public SerializationException(final Throwable cause) {
        super("Could not write to / read from a file", cause);
    }

}
