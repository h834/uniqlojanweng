package io.grpc;

import io.grpc.h;
import io.grpc.l;
import java.util.Map;
import wd.h;

/* compiled from: LoadBalancerProvider.java */
/* loaded from: classes2.dex */
public abstract class i extends h.c {

    /* renamed from: a, reason: collision with root package name */
    public static final l.b f17235a = new l.b(new a());

    /* compiled from: LoadBalancerProvider.java */
    /* loaded from: classes2.dex */
    public static final class a {
        public final String toString() {
            return "service config is unused";
        }
    }

    public abstract String b();

    public abstract int c();

    public abstract boolean d();

    public l.b e(Map<String, ?> map) {
        return f17235a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return super.hashCode();
    }

    public final String toString() {
        h.a c10 = wd.h.c(this);
        c10.b(b(), "policy");
        c10.d(String.valueOf(c()), "priority");
        c10.c("available", d());
        return c10.toString();
    }
}
