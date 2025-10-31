package io.grpc;

import aj.t;
import java.net.URI;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import mp.j0;
import mp.l0;
import mp.o0;
import np.i0;
import wd.h;

/* compiled from: NameResolver.java */
/* loaded from: classes2.dex */
public abstract class l {

    /* compiled from: NameResolver.java */
    /* loaded from: classes2.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final int f17241a;

        /* renamed from: b, reason: collision with root package name */
        public final j0 f17242b;

        /* renamed from: c, reason: collision with root package name */
        public final o0 f17243c;

        /* renamed from: d, reason: collision with root package name */
        public final f f17244d;

        /* renamed from: e, reason: collision with root package name */
        public final ScheduledExecutorService f17245e;

        /* renamed from: f, reason: collision with root package name */
        public final mp.c f17246f;

        /* renamed from: g, reason: collision with root package name */
        public final Executor f17247g;
        public final String h;

        public a(Integer num, j0 j0Var, o0 o0Var, f fVar, ScheduledExecutorService scheduledExecutorService, mp.c cVar, Executor executor, String str) {
            t.t(num, "defaultPort not set");
            this.f17241a = num.intValue();
            t.t(j0Var, "proxyDetector not set");
            this.f17242b = j0Var;
            t.t(o0Var, "syncContext not set");
            this.f17243c = o0Var;
            t.t(fVar, "serviceConfigParser not set");
            this.f17244d = fVar;
            this.f17245e = scheduledExecutorService;
            this.f17246f = cVar;
            this.f17247g = executor;
            this.h = str;
        }

        public final String toString() {
            h.a c10 = wd.h.c(this);
            c10.d(String.valueOf(this.f17241a), "defaultPort");
            c10.b(this.f17242b, "proxyDetector");
            c10.b(this.f17243c, "syncContext");
            c10.b(this.f17244d, "serviceConfigParser");
            c10.b(this.f17245e, "scheduledExecutorService");
            c10.b(this.f17246f, "channelLogger");
            c10.b(this.f17247g, "executor");
            c10.b(this.h, "overrideAuthority");
            return c10.toString();
        }
    }

    /* compiled from: NameResolver.java */
    /* loaded from: classes2.dex */
    public static abstract class c {
        public abstract void a();

        public abstract i0 b(URI uri, a aVar);
    }

    /* compiled from: NameResolver.java */
    /* loaded from: classes2.dex */
    public static abstract class d {
        public abstract void a(l0 l0Var);

        public abstract void b(e eVar);
    }

    /* compiled from: NameResolver.java */
    /* loaded from: classes2.dex */
    public static final class e {

        /* renamed from: a, reason: collision with root package name */
        public final List<io.grpc.d> f17250a;

        /* renamed from: b, reason: collision with root package name */
        public final io.grpc.a f17251b;

        /* renamed from: c, reason: collision with root package name */
        public final b f17252c;

        public e(List<io.grpc.d> list, io.grpc.a aVar, b bVar) {
            this.f17250a = Collections.unmodifiableList(new ArrayList(list));
            t.t(aVar, "attributes");
            this.f17251b = aVar;
            this.f17252c = bVar;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            if (!a7.g.I(this.f17250a, eVar.f17250a) || !a7.g.I(this.f17251b, eVar.f17251b) || !a7.g.I(this.f17252c, eVar.f17252c)) {
                return false;
            }
            return true;
        }

        public final int hashCode() {
            return Arrays.hashCode(new Object[]{this.f17250a, this.f17251b, this.f17252c});
        }

        public final String toString() {
            h.a c10 = wd.h.c(this);
            c10.b(this.f17250a, "addresses");
            c10.b(this.f17251b, "attributes");
            c10.b(this.f17252c, "serviceConfig");
            return c10.toString();
        }
    }

    /* compiled from: NameResolver.java */
    /* loaded from: classes2.dex */
    public static abstract class f {
        public abstract b a(Map<String, ?> map);
    }

    public abstract String a();

    public abstract void b();

    public abstract void c();

    public abstract void d(d dVar);

    /* compiled from: NameResolver.java */
    /* loaded from: classes2.dex */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        public final l0 f17248a;

        /* renamed from: b, reason: collision with root package name */
        public final Object f17249b;

        public b(Object obj) {
            this.f17249b = obj;
            this.f17248a = null;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || b.class != obj.getClass()) {
                return false;
            }
            b bVar = (b) obj;
            if (a7.g.I(this.f17248a, bVar.f17248a) && a7.g.I(this.f17249b, bVar.f17249b)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Arrays.hashCode(new Object[]{this.f17248a, this.f17249b});
        }

        public final String toString() {
            Object obj = this.f17249b;
            if (obj != null) {
                h.a c10 = wd.h.c(this);
                c10.b(obj, "config");
                return c10.toString();
            }
            h.a c11 = wd.h.c(this);
            c11.b(this.f17248a, "error");
            return c11.toString();
        }

        public b(l0 l0Var) {
            this.f17249b = null;
            t.t(l0Var, "status");
            this.f17248a = l0Var;
            t.k(l0Var, "cannot use OK status: %s", !l0Var.f());
        }
    }
}
