package com.google.zxing;

/* loaded from: classes2.dex */
public final class ChecksumException extends ReaderException {

    /* renamed from: c, reason: collision with root package name */
    public static final ChecksumException f10500c;

    static {
        ChecksumException checksumException = new ChecksumException();
        f10500c = checksumException;
        checksumException.setStackTrace(ReaderException.f10504b);
    }

    private ChecksumException() {
    }

    public static ChecksumException a() {
        if (ReaderException.f10503a) {
            return new ChecksumException();
        }
        return f10500c;
    }
}
