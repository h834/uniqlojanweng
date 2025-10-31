package com.google.gson.internal;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import jh.h;
import jh.w;
import jh.x;
import kh.d;
import ph.c;

/* loaded from: classes2.dex */
public final class Excluder implements x, Cloneable {

    /* renamed from: f, reason: collision with root package name */
    public static final Excluder f10188f = new Excluder();

    /* renamed from: a, reason: collision with root package name */
    public final double f10189a = -1.0d;

    /* renamed from: b, reason: collision with root package name */
    public final int f10190b = 136;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f10191c = true;

    /* renamed from: d, reason: collision with root package name */
    public final List<jh.a> f10192d = Collections.emptyList();

    /* renamed from: e, reason: collision with root package name */
    public final List<jh.a> f10193e = Collections.emptyList();

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* loaded from: classes2.dex */
    public class a<T> extends w<T> {

        /* renamed from: a, reason: collision with root package name */
        public w<T> f10194a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f10195b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ boolean f10196c;

        /* renamed from: d, reason: collision with root package name */
        public final /* synthetic */ h f10197d;

        /* renamed from: e, reason: collision with root package name */
        public final /* synthetic */ oh.a f10198e;

        public a(boolean z10, boolean z11, h hVar, oh.a aVar) {
            this.f10195b = z10;
            this.f10196c = z11;
            this.f10197d = hVar;
            this.f10198e = aVar;
        }

        @Override // jh.w
        public final T a(ph.a aVar) {
            if (this.f10195b) {
                aVar.U0();
                return null;
            }
            w<T> wVar = this.f10194a;
            if (wVar == null) {
                wVar = this.f10197d.h(Excluder.this, this.f10198e);
                this.f10194a = wVar;
            }
            return wVar.a(aVar);
        }

        @Override // jh.w
        public final void b(c cVar, T t7) {
            if (this.f10196c) {
                cVar.m0();
                return;
            }
            w<T> wVar = this.f10194a;
            if (wVar == null) {
                wVar = this.f10197d.h(Excluder.this, this.f10198e);
                this.f10194a = wVar;
            }
            wVar.b(cVar, t7);
        }
    }

    public static boolean e(Class cls) {
        boolean z10;
        if (Enum.class.isAssignableFrom(cls)) {
            return false;
        }
        if ((cls.getModifiers() & 8) != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            return false;
        }
        if (!cls.isAnonymousClass() && !cls.isLocalClass()) {
            return false;
        }
        return true;
    }

    @Override // jh.x
    public final <T> w<T> b(h hVar, oh.a<T> aVar) {
        boolean z10;
        boolean z11;
        Class<? super T> rawType = aVar.getRawType();
        boolean c10 = c(rawType);
        if (!c10 && !d(rawType, true)) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (!c10 && !d(rawType, false)) {
            z11 = false;
        } else {
            z11 = true;
        }
        if (!z10 && !z11) {
            return null;
        }
        return new a(z11, z10, hVar, aVar);
    }

    public final boolean c(Class<?> cls) {
        boolean z10;
        if (this.f10189a != -1.0d && !f((kh.c) cls.getAnnotation(kh.c.class), (d) cls.getAnnotation(d.class))) {
            return true;
        }
        if (!this.f10191c) {
            boolean z11 = false;
            if (cls.isMemberClass()) {
                if ((cls.getModifiers() & 8) != 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (!z10) {
                    z11 = true;
                }
            }
            if (z11) {
                return true;
            }
        }
        return e(cls);
    }

    public final Object clone() {
        try {
            return (Excluder) super.clone();
        } catch (CloneNotSupportedException e10) {
            throw new AssertionError(e10);
        }
    }

    public final boolean d(Class<?> cls, boolean z10) {
        List<jh.a> list;
        if (z10) {
            list = this.f10192d;
        } else {
            list = this.f10193e;
        }
        Iterator<jh.a> it = list.iterator();
        while (it.hasNext()) {
            if (it.next().a()) {
                return true;
            }
        }
        return false;
    }

    public final boolean f(kh.c cVar, d dVar) {
        boolean z10;
        boolean z11;
        double d5 = this.f10189a;
        if (cVar != null && d5 < cVar.value()) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (!z10) {
            return false;
        }
        if (dVar != null && d5 >= dVar.value()) {
            z11 = false;
        } else {
            z11 = true;
        }
        if (!z11) {
            return false;
        }
        return true;
    }
}
