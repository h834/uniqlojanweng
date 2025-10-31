package com.google.zxing;

import com.google.zxing.common.reedsolomon.ReedSolomonException;

/* loaded from: classes2.dex */
public final class FormatException extends ReaderException {

    /* renamed from: c, reason: collision with root package name */
    public static final FormatException f10501c;

    static {
        FormatException formatException = new FormatException();
        f10501c = formatException;
        formatException.setStackTrace(ReaderException.f10504b);
    }

    private FormatException() {
    }

    public static FormatException a() {
        if (ReaderException.f10503a) {
            return new FormatException();
        }
        return f10501c;
    }

    public FormatException(ReedSolomonException reedSolomonException) {
        super(reedSolomonException);
    }
}
