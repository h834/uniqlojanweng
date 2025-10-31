package io.grpc;

import mp.f0;
import mp.l0;

/* loaded from: classes2.dex */
public class StatusException extends Exception {

    /* renamed from: a, reason: collision with root package name */
    public final l0 f17168a;

    /* renamed from: b, reason: collision with root package name */
    public final f0 f17169b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f17170c;

    public StatusException(l0 l0Var) {
        super(l0.c(l0Var), l0Var.f23513c);
        this.f17168a = l0Var;
        this.f17169b = null;
        this.f17170c = true;
        fillInStackTrace();
    }

    @Override // java.lang.Throwable
    public final synchronized Throwable fillInStackTrace() {
        Throwable th2;
        if (this.f17170c) {
            th2 = super.fillInStackTrace();
        } else {
            th2 = this;
        }
        return th2;
    }
}
