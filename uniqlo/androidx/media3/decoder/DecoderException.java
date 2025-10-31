package androidx.media3.decoder;

import androidx.media3.common.ParserException;

/* loaded from: classes.dex */
public class DecoderException extends Exception {
    public DecoderException(String str) {
        super(str);
    }

    public DecoderException(ParserException parserException) {
        super(parserException);
    }

    public DecoderException(String str, Throwable th2) {
        super(str, th2);
    }
}
