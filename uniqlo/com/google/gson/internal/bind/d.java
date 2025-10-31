package com.google.gson.internal.bind;

import java.io.Serializable;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import jh.h;
import jh.t;
import jh.u;
import jh.w;
import jh.x;
import lh.l;

/* compiled from: ObjectTypeAdapter.java */
/* loaded from: classes2.dex */
public final class d extends w<Object> {

    /* renamed from: c, reason: collision with root package name */
    public static final x f10292c = new ObjectTypeAdapter$1(t.DOUBLE);

    /* renamed from: a, reason: collision with root package name */
    public final h f10293a;

    /* renamed from: b, reason: collision with root package name */
    public final u f10294b;

    /* compiled from: ObjectTypeAdapter.java */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f10295a;

        static {
            int[] iArr = new int[ph.b.values().length];
            f10295a = iArr;
            try {
                iArr[ph.b.BEGIN_ARRAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10295a[ph.b.BEGIN_OBJECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f10295a[ph.b.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f10295a[ph.b.NUMBER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f10295a[ph.b.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f10295a[ph.b.NULL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public d(h hVar, u uVar) {
        this.f10293a = hVar;
        this.f10294b = uVar;
    }

    public static x c(t tVar) {
        if (tVar == t.DOUBLE) {
            return f10292c;
        }
        return new ObjectTypeAdapter$1(tVar);
    }

    public static Serializable e(ph.a aVar, ph.b bVar) {
        int i10 = a.f10295a[bVar.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                return null;
            }
            aVar.h();
            return new l();
        }
        aVar.a();
        return new ArrayList();
    }

    @Override // jh.w
    public final Object a(ph.a aVar) {
        String str;
        boolean z10;
        Serializable serializable;
        ph.b O0 = aVar.O0();
        Object e10 = e(aVar, O0);
        if (e10 == null) {
            return d(aVar, O0);
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        while (true) {
            if (aVar.s0()) {
                if (e10 instanceof Map) {
                    str = aVar.I0();
                } else {
                    str = null;
                }
                ph.b O02 = aVar.O0();
                Serializable e11 = e(aVar, O02);
                if (e11 != null) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (e11 == null) {
                    serializable = d(aVar, O02);
                } else {
                    serializable = e11;
                }
                if (e10 instanceof List) {
                    ((List) e10).add(serializable);
                } else {
                    ((Map) e10).put(str, serializable);
                }
                if (z10) {
                    arrayDeque.addLast(e10);
                    e10 = serializable;
                }
            } else {
                if (e10 instanceof List) {
                    aVar.d0();
                } else {
                    aVar.e0();
                }
                if (arrayDeque.isEmpty()) {
                    return e10;
                }
                e10 = arrayDeque.removeLast();
            }
        }
    }

    @Override // jh.w
    public final void b(ph.c cVar, Object obj) {
        if (obj == null) {
            cVar.m0();
            return;
        }
        Class<?> cls = obj.getClass();
        h hVar = this.f10293a;
        hVar.getClass();
        w g4 = hVar.g(oh.a.get((Class) cls));
        if (g4 instanceof d) {
            cVar.C();
            cVar.e0();
        } else {
            g4.b(cVar, obj);
        }
    }

    public final Serializable d(ph.a aVar, ph.b bVar) {
        int i10 = a.f10295a[bVar.ordinal()];
        if (i10 != 3) {
            if (i10 != 4) {
                if (i10 != 5) {
                    if (i10 == 6) {
                        aVar.K0();
                        return null;
                    }
                    throw new IllegalStateException("Unexpected token: " + bVar);
                }
                return Boolean.valueOf(aVar.y0());
            }
            return this.f10294b.readNumber(aVar);
        }
        return aVar.M0();
    }
}
