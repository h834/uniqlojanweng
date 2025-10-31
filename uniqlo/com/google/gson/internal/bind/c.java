package com.google.gson.internal.bind;

import com.google.gson.JsonSyntaxException;
import jh.h;
import jh.t;
import jh.u;
import jh.w;
import jh.x;

/* compiled from: NumberTypeAdapter.java */
/* loaded from: classes2.dex */
public final class c extends w<Number> {

    /* renamed from: b, reason: collision with root package name */
    public static final x f10289b = c(t.LAZILY_PARSED_NUMBER);

    /* renamed from: a, reason: collision with root package name */
    public final u f10290a;

    /* compiled from: NumberTypeAdapter.java */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f10291a;

        static {
            int[] iArr = new int[ph.b.values().length];
            f10291a = iArr;
            try {
                iArr[ph.b.NULL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10291a[ph.b.NUMBER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f10291a[ph.b.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public c(t tVar) {
        this.f10290a = tVar;
    }

    public static x c(t tVar) {
        final c cVar = new c(tVar);
        return new x() { // from class: com.google.gson.internal.bind.NumberTypeAdapter$1
            @Override // jh.x
            public final <T> w<T> b(h hVar, oh.a<T> aVar) {
                if (aVar.getRawType() == Number.class) {
                    return c.this;
                }
                return null;
            }
        };
    }

    @Override // jh.w
    public final Number a(ph.a aVar) {
        ph.b O0 = aVar.O0();
        int i10 = a.f10291a[O0.ordinal()];
        if (i10 != 1) {
            if (i10 != 2 && i10 != 3) {
                throw new JsonSyntaxException("Expecting number, got: " + O0 + "; at path " + aVar.i0());
            }
            return this.f10290a.readNumber(aVar);
        }
        aVar.K0();
        return null;
    }

    @Override // jh.w
    public final void b(ph.c cVar, Number number) {
        cVar.B0(number);
    }
}
