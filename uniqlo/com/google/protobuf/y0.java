package com.google.protobuf;

import com.google.protobuf.d0;
import com.google.protobuf.f0;
import java.nio.charset.Charset;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: Protobuf.java */
/* loaded from: classes2.dex */
public final class y0 {

    /* renamed from: c, reason: collision with root package name */
    public static final y0 f10492c = new y0();

    /* renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f10494b = new ConcurrentHashMap();

    /* renamed from: a, reason: collision with root package name */
    public final f0 f10493a = new f0();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v7, types: [com.google.protobuf.r0] */
    /* JADX WARN: Type inference failed for: r4v9, types: [com.google.protobuf.r0] */
    public final <T> c1<T> a(Class<T> cls) {
        q0 v4;
        q0 q0Var;
        Class<?> cls2;
        Charset charset = w.f10490a;
        if (cls != null) {
            ConcurrentHashMap concurrentHashMap = this.f10494b;
            c1<T> c1Var = (c1) concurrentHashMap.get(cls);
            if (c1Var == null) {
                f0 f0Var = this.f10493a;
                f0Var.getClass();
                Class<?> cls3 = d1.f10343a;
                if (!u.class.isAssignableFrom(cls) && (cls2 = d1.f10343a) != null && !cls2.isAssignableFrom(cls)) {
                    throw new IllegalArgumentException("Message classes must extend GeneratedMessageV3 or GeneratedMessageLite");
                }
                l0 a10 = f0Var.f10354a.a(cls);
                if (a10.a()) {
                    if (u.class.isAssignableFrom(cls)) {
                        q0Var = new r0(d1.f10345c, p.f10446a, a10.b());
                    } else {
                        h1<?, ?> h1Var = d1.f10344b;
                        n<?> nVar = p.f10447b;
                        if (nVar != null) {
                            q0Var = new r0(h1Var, nVar, a10.b());
                        } else {
                            throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
                        }
                    }
                    v4 = q0Var;
                } else {
                    boolean z10 = false;
                    if (u.class.isAssignableFrom(cls)) {
                        if (f0.b.f10355a[a10.c().ordinal()] != 1) {
                            z10 = true;
                        }
                        if (z10) {
                            v4 = q0.v(a10, u0.f10486b, d0.f10341b, d1.f10345c, p.f10446a, k0.f10426b);
                        } else {
                            v4 = q0.v(a10, u0.f10486b, d0.f10341b, d1.f10345c, null, k0.f10426b);
                        }
                    } else {
                        if (f0.b.f10355a[a10.c().ordinal()] != 1) {
                            z10 = true;
                        }
                        if (z10) {
                            s0 s0Var = u0.f10485a;
                            d0.a aVar = d0.f10340a;
                            h1<?, ?> h1Var2 = d1.f10344b;
                            n<?> nVar2 = p.f10447b;
                            if (nVar2 != null) {
                                v4 = q0.v(a10, s0Var, aVar, h1Var2, nVar2, k0.f10425a);
                            } else {
                                throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
                            }
                        } else {
                            v4 = q0.v(a10, u0.f10485a, d0.f10340a, d1.f10344b, null, k0.f10425a);
                        }
                    }
                }
                c1<T> c1Var2 = (c1) concurrentHashMap.putIfAbsent(cls, v4);
                if (c1Var2 != null) {
                    return c1Var2;
                }
                return v4;
            }
            return c1Var;
        }
        throw new NullPointerException("messageType");
    }
}
