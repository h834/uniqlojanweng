package com.uniqlo.ja.catalogue.screen.common;

import java.io.IOException;
import kotlin.Metadata;

/* compiled from: NetworkNotAvailableException.kt */
@Metadata
/* loaded from: classes2.dex */
public final class NetworkNotAvailableException extends IOException {

    /* renamed from: a, reason: collision with root package name */
    public final String f10665a;

    public NetworkNotAvailableException() {
        this(null);
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return this.f10665a;
    }

    public NetworkNotAvailableException(String str) {
        super(str);
        this.f10665a = str;
    }
}
