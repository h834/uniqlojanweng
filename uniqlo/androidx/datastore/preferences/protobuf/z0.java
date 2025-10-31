package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.e0;
import java.nio.charset.Charset;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: Protobuf.java */
/* loaded from: classes.dex */
public final class z0 {

    /* renamed from: c, reason: collision with root package name */
    public static final z0 f3243c = new z0();

    /* renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f3245b = new ConcurrentHashMap();

    /* renamed from: a, reason: collision with root package name */
    public final g0 f3244a = new g0();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v6, types: [androidx.datastore.preferences.protobuf.s0] */
    /* JADX WARN: Type inference failed for: r4v8, types: [androidx.datastore.preferences.protobuf.s0] */
    public final <T> d1<T> a(Class<T> cls) {
        r0 v4;
        r0 r0Var;
        Class<?> cls2;
        Charset charset = y.f3241a;
        if (cls != null) {
            ConcurrentHashMap concurrentHashMap = this.f3245b;
            d1<T> d1Var = (d1) concurrentHashMap.get(cls);
            if (d1Var == null) {
                g0 g0Var = this.f3244a;
                g0Var.getClass();
                Class<?> cls3 = e1.f3098a;
                if (!w.class.isAssignableFrom(cls) && (cls2 = e1.f3098a) != null && !cls2.isAssignableFrom(cls)) {
                    throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
                }
                m0 a10 = g0Var.f3109a.a(cls);
                if (a10.a()) {
                    if (w.class.isAssignableFrom(cls)) {
                        r0Var = new s0(e1.f3101d, r.f3198a, a10.b());
                    } else {
                        i1<?, ?> i1Var = e1.f3099b;
                        p<?> pVar = r.f3199b;
                        if (pVar != null) {
                            r0Var = new s0(i1Var, pVar, a10.b());
                        } else {
                            throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
                        }
                    }
                    v4 = r0Var;
                } else {
                    boolean z10 = true;
                    if (w.class.isAssignableFrom(cls)) {
                        if (a10.c() != y0.PROTO2) {
                            z10 = false;
                        }
                        if (z10) {
                            v4 = r0.v(a10, v0.f3235b, e0.f3096b, e1.f3101d, r.f3198a, l0.f3178b);
                        } else {
                            v4 = r0.v(a10, v0.f3235b, e0.f3096b, e1.f3101d, null, l0.f3178b);
                        }
                    } else {
                        if (a10.c() != y0.PROTO2) {
                            z10 = false;
                        }
                        if (z10) {
                            t0 t0Var = v0.f3234a;
                            e0.a aVar = e0.f3095a;
                            i1<?, ?> i1Var2 = e1.f3099b;
                            p<?> pVar2 = r.f3199b;
                            if (pVar2 != null) {
                                v4 = r0.v(a10, t0Var, aVar, i1Var2, pVar2, l0.f3177a);
                            } else {
                                throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
                            }
                        } else {
                            v4 = r0.v(a10, v0.f3234a, e0.f3095a, e1.f3100c, null, l0.f3177a);
                        }
                    }
                }
                d1<T> d1Var2 = (d1) concurrentHashMap.putIfAbsent(cls, v4);
                if (d1Var2 != null) {
                    return d1Var2;
                }
                return v4;
            }
            return d1Var;
        }
        throw new NullPointerException("messageType");
    }
}
