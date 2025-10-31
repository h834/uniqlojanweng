package io.grpc;

import aj.t;
import io.grpc.b;
import mp.f0;
import wd.h;

/* compiled from: ClientStreamTracer.java */
/* loaded from: classes2.dex */
public abstract class c extends androidx.datastore.preferences.protobuf.f {

    /* renamed from: b, reason: collision with root package name */
    public static final b.C0242b<Long> f17199b = new b.C0242b<>("io.grpc.ClientStreamTracer.NAME_RESOLUTION_DELAYED");

    /* compiled from: ClientStreamTracer.java */
    /* loaded from: classes2.dex */
    public static abstract class a {
        public c a(b bVar, f0 f0Var) {
            throw new UnsupportedOperationException("Not implemented");
        }
    }

    /* compiled from: ClientStreamTracer.java */
    /* loaded from: classes2.dex */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        public final io.grpc.b f17200a;

        /* renamed from: b, reason: collision with root package name */
        public final int f17201b;

        /* renamed from: c, reason: collision with root package name */
        public final boolean f17202c;

        public b(io.grpc.b bVar, int i10, boolean z10) {
            t.t(bVar, "callOptions");
            this.f17200a = bVar;
            this.f17201b = i10;
            this.f17202c = z10;
        }

        public final String toString() {
            h.a c10 = wd.h.c(this);
            c10.b(this.f17200a, "callOptions");
            c10.d(String.valueOf(this.f17201b), "previousAttempts");
            c10.c("isTransparentRetry", this.f17202c);
            return c10.toString();
        }
    }

    public void e0() {
    }

    public void f0() {
    }

    public void h0() {
    }

    public void g0(f0 f0Var) {
    }

    public void i0(io.grpc.a aVar, f0 f0Var) {
    }
}
