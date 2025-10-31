package com.google.zxing;

/* loaded from: classes2.dex */
public final class NotFoundException extends ReaderException {

    /* renamed from: c, reason: collision with root package name */
    public static final NotFoundException f10502c;

    static {
        NotFoundException notFoundException = new NotFoundException();
        f10502c = notFoundException;
        notFoundException.setStackTrace(ReaderException.f10504b);
    }

    private NotFoundException() {
    }
}
