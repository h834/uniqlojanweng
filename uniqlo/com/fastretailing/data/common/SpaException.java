package com.fastretailing.data.common;

import kotlin.Metadata;

/* compiled from: ApiErrorHandler.kt */
@Metadata
/* loaded from: classes.dex */
public final class SpaException extends Exception {

    /* renamed from: a, reason: collision with root package name */
    public final Integer f7982a;

    /* renamed from: b, reason: collision with root package name */
    public final Integer f7983b;

    public SpaException(Integer num, Integer num2, Throwable th2) {
        super(th2);
        this.f7982a = num;
        this.f7983b = num2;
    }
}
