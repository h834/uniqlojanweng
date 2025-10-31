package io.grpc;

import aj.t;
import io.grpc.a;
import mp.l0;

/* compiled from: InternalConfigSelector.java */
/* loaded from: classes2.dex */
public abstract class g {

    /* renamed from: a, reason: collision with root package name */
    public static final a.b<g> f17210a = new a.b<>("internal:io.grpc.config-selector");

    /* compiled from: InternalConfigSelector.java */
    /* loaded from: classes2.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final l0 f17211a;

        /* renamed from: b, reason: collision with root package name */
        public final Object f17212b;

        /* renamed from: c, reason: collision with root package name */
        public final mp.e f17213c;

        public a(l0 l0Var, Object obj) {
            t.t(l0Var, "status");
            this.f17211a = l0Var;
            this.f17212b = obj;
            this.f17213c = null;
        }
    }

    public abstract a a();
}
