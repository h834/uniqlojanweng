package io.objectbox;

import io.objectbox.converter.PropertyConverter;
import java.io.Serializable;

/* compiled from: Property.java */
/* loaded from: classes2.dex */
public final class f<ENTITY> implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    public final c<ENTITY> f17367a;

    /* renamed from: b, reason: collision with root package name */
    public final int f17368b;

    /* renamed from: c, reason: collision with root package name */
    public final String f17369c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f17370d;

    /* renamed from: e, reason: collision with root package name */
    public final String f17371e;

    /* renamed from: f, reason: collision with root package name */
    public final Class<? extends PropertyConverter> f17372f;

    /* renamed from: i, reason: collision with root package name */
    public final Class<?> f17373i;

    /* renamed from: p, reason: collision with root package name */
    public boolean f17374p;

    public f(c cVar, int i10, int i11, String str) {
        this(cVar, i10, i11, str, false, str, null, null);
    }

    public final int a() {
        int i10 = this.f17368b;
        if (i10 > 0) {
            return i10;
        }
        throw new IllegalStateException("Illegal property ID " + i10 + " for " + this);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Property \"");
        sb2.append(this.f17369c);
        sb2.append("\" (ID: ");
        return a0.f.k(sb2, this.f17368b, ")");
    }

    public f(c cVar, int i10, int i11) {
        this(cVar, i11, "productId", true, "productId", null, null);
    }

    public f(c cVar, int i10, String str, String str2) {
        this(cVar, 0, i10, str, true, str2, null, null);
    }

    public f(c cVar, int i10, int i11, String str, boolean z10, String str2, Class cls, Class cls2) {
        this(cVar, i11, str, false, str2, cls, cls2);
    }

    public f(c cVar, int i10, String str, boolean z10, String str2, Class cls, Class cls2) {
        this.f17367a = cVar;
        this.f17368b = i10;
        this.f17369c = str;
        this.f17370d = z10;
        this.f17371e = str2;
        this.f17372f = cls;
        this.f17373i = cls2;
    }
}
