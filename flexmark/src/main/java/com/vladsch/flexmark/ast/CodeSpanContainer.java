package com.vladsch.flexmark.ast;

import com.vladsch.flexmark.util.sequence.BasedSequence;
import org.jetbrains.annotations.NotNull;

/**
 * An enclosing element whose own delimiters can be escaped inside a code span.
 */
public interface CodeSpanContainer {
    @NotNull CharSequence unescapeCodeSpan(@NotNull BasedSequence text);
}
