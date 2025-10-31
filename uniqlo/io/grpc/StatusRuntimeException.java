package io.grpc;

import mp.f0;
import mp.l0;

/* loaded from: classes2.dex */
public class StatusRuntimeException extends RuntimeException {

    /* renamed from: a, reason: collision with root package name */
    public final l0 f17171a;

    /* renamed from: b, reason: collision with root package name */
    public final f0 f17172b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f17173c;

    public StatusRuntimeException(f0 f0Var, l0 l0Var) {
        super(l0.c(l0Var), l0Var.f23513c);
        this.f17171a = l0Var;
        this.f17172b = f0Var;
        this.f17173c = true;
        fillInStackTrace();
    }

    @Override // java.lang.Throwable
    public final synchronized Throwable fillInStackTrace() {
        Throwable th2;
        if (this.f17173c) {
            th2 = super.fillInStackTrace();
        } else {
            th2 = this;
        }
        return th2;
    }
}
