package com.fastretailing.data.common;

import kotlin.Metadata;

/* compiled from: ApiErrorHandler.kt */
@Metadata
/* loaded from: classes.dex */
public final class ApiException extends Exception {

    /* renamed from: a, reason: collision with root package name */
    public final int f7977a;

    /* renamed from: b, reason: collision with root package name */
    public final String f7978b;

    public ApiException(int i10, String str, String str2, Throwable th2) {
        super(str2, th2);
        this.f7977a = i10;
        this.f7978b = str;
    }
}
