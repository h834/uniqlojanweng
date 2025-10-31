package com.fastretailing.data.common;

import a0.a;
import java.io.IOException;
import kotlin.Metadata;
import w7.a0;

/* compiled from: ApiErrorHandler.kt */
@Metadata
/* loaded from: classes.dex */
public final class QueueItException extends IOException {

    /* renamed from: a, reason: collision with root package name */
    public final int f7979a;

    /* renamed from: b, reason: collision with root package name */
    public final String f7980b;

    /* renamed from: c, reason: collision with root package name */
    public final a0 f7981c;

    public QueueItException(int i10, String str, a0 a0Var) {
        super(a.k("Must be queued in: ", str));
        this.f7979a = i10;
        this.f7980b = str;
        this.f7981c = a0Var;
    }
}
