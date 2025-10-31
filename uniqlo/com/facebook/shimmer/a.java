package com.facebook.shimmer;

import a0.f;
import ag.x;
import android.content.res.TypedArray;
import android.graphics.RectF;

/* compiled from: Shimmer.java */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final float[] f7931a = new float[4];

    /* renamed from: b, reason: collision with root package name */
    public final int[] f7932b = new int[4];

    /* renamed from: c, reason: collision with root package name */
    public int f7933c;

    /* renamed from: d, reason: collision with root package name */
    public int f7934d;

    /* renamed from: e, reason: collision with root package name */
    public int f7935e;

    /* renamed from: f, reason: collision with root package name */
    public int f7936f;

    /* renamed from: g, reason: collision with root package name */
    public int f7937g;
    public int h;

    /* renamed from: i, reason: collision with root package name */
    public float f7938i;

    /* renamed from: j, reason: collision with root package name */
    public float f7939j;

    /* renamed from: k, reason: collision with root package name */
    public float f7940k;

    /* renamed from: l, reason: collision with root package name */
    public float f7941l;

    /* renamed from: m, reason: collision with root package name */
    public float f7942m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f7943n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f7944o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f7945p;

    /* renamed from: q, reason: collision with root package name */
    public int f7946q;

    /* renamed from: r, reason: collision with root package name */
    public int f7947r;

    /* renamed from: s, reason: collision with root package name */
    public long f7948s;

    /* renamed from: t, reason: collision with root package name */
    public long f7949t;

    /* compiled from: Shimmer.java */
    /* loaded from: classes.dex */
    public static abstract class b<T extends b<T>> {

        /* renamed from: a, reason: collision with root package name */
        public final a f7950a = new a();

        public final a a() {
            a aVar = this.f7950a;
            int i10 = aVar.f7936f;
            int[] iArr = aVar.f7932b;
            if (i10 != 1) {
                int i11 = aVar.f7935e;
                iArr[0] = i11;
                int i12 = aVar.f7934d;
                iArr[1] = i12;
                iArr[2] = i12;
                iArr[3] = i11;
            } else {
                int i13 = aVar.f7934d;
                iArr[0] = i13;
                iArr[1] = i13;
                int i14 = aVar.f7935e;
                iArr[2] = i14;
                iArr[3] = i14;
            }
            float[] fArr = aVar.f7931a;
            if (i10 != 1) {
                fArr[0] = Math.max(((1.0f - aVar.f7940k) - aVar.f7941l) / 2.0f, 0.0f);
                fArr[1] = Math.max(((1.0f - aVar.f7940k) - 0.001f) / 2.0f, 0.0f);
                fArr[2] = Math.min(((aVar.f7940k + 1.0f) + 0.001f) / 2.0f, 1.0f);
                fArr[3] = Math.min(((aVar.f7940k + 1.0f) + aVar.f7941l) / 2.0f, 1.0f);
            } else {
                fArr[0] = 0.0f;
                fArr[1] = Math.min(aVar.f7940k, 1.0f);
                fArr[2] = Math.min(aVar.f7940k + aVar.f7941l, 1.0f);
                fArr[3] = 1.0f;
            }
            return aVar;
        }

        public T b(TypedArray typedArray) {
            boolean hasValue = typedArray.hasValue(3);
            a aVar = this.f7950a;
            if (hasValue) {
                aVar.f7943n = typedArray.getBoolean(3, aVar.f7943n);
                c();
            }
            if (typedArray.hasValue(0)) {
                aVar.f7944o = typedArray.getBoolean(0, aVar.f7944o);
                c();
            }
            if (typedArray.hasValue(1)) {
                aVar.f7935e = (((int) (Math.min(1.0f, Math.max(0.0f, typedArray.getFloat(1, 0.3f))) * 255.0f)) << 24) | (aVar.f7935e & 16777215);
                c();
            }
            if (typedArray.hasValue(11)) {
                aVar.f7934d = (((int) (Math.min(1.0f, Math.max(0.0f, typedArray.getFloat(11, 1.0f))) * 255.0f)) << 24) | (aVar.f7934d & 16777215);
                c();
            }
            if (typedArray.hasValue(7)) {
                long j10 = typedArray.getInt(7, (int) aVar.f7948s);
                if (j10 >= 0) {
                    aVar.f7948s = j10;
                    c();
                } else {
                    throw new IllegalArgumentException(f.g("Given a negative duration: ", j10));
                }
            }
            if (typedArray.hasValue(14)) {
                aVar.f7946q = typedArray.getInt(14, aVar.f7946q);
                c();
            }
            if (typedArray.hasValue(15)) {
                long j11 = typedArray.getInt(15, (int) aVar.f7949t);
                if (j11 >= 0) {
                    aVar.f7949t = j11;
                    c();
                } else {
                    throw new IllegalArgumentException(f.g("Given a negative repeat delay: ", j11));
                }
            }
            if (typedArray.hasValue(16)) {
                aVar.f7947r = typedArray.getInt(16, aVar.f7947r);
                c();
            }
            if (typedArray.hasValue(5)) {
                int i10 = typedArray.getInt(5, aVar.f7933c);
                if (i10 != 1) {
                    if (i10 != 2) {
                        if (i10 != 3) {
                            aVar.f7933c = 0;
                            c();
                        } else {
                            aVar.f7933c = 3;
                            c();
                        }
                    } else {
                        aVar.f7933c = 2;
                        c();
                    }
                } else {
                    aVar.f7933c = 1;
                    c();
                }
            }
            if (typedArray.hasValue(17)) {
                if (typedArray.getInt(17, aVar.f7936f) != 1) {
                    aVar.f7936f = 0;
                    c();
                } else {
                    aVar.f7936f = 1;
                    c();
                }
            }
            if (typedArray.hasValue(6)) {
                float f10 = typedArray.getFloat(6, aVar.f7941l);
                if (f10 >= 0.0f) {
                    aVar.f7941l = f10;
                    c();
                } else {
                    throw new IllegalArgumentException("Given invalid dropoff value: " + f10);
                }
            }
            if (typedArray.hasValue(9)) {
                int dimensionPixelSize = typedArray.getDimensionPixelSize(9, aVar.f7937g);
                if (dimensionPixelSize >= 0) {
                    aVar.f7937g = dimensionPixelSize;
                    c();
                } else {
                    throw new IllegalArgumentException(x.f("Given invalid width: ", dimensionPixelSize));
                }
            }
            if (typedArray.hasValue(8)) {
                int dimensionPixelSize2 = typedArray.getDimensionPixelSize(8, aVar.h);
                if (dimensionPixelSize2 >= 0) {
                    aVar.h = dimensionPixelSize2;
                    c();
                } else {
                    throw new IllegalArgumentException(x.f("Given invalid height: ", dimensionPixelSize2));
                }
            }
            if (typedArray.hasValue(13)) {
                float f11 = typedArray.getFloat(13, aVar.f7940k);
                if (f11 >= 0.0f) {
                    aVar.f7940k = f11;
                    c();
                } else {
                    throw new IllegalArgumentException("Given invalid intensity value: " + f11);
                }
            }
            if (typedArray.hasValue(19)) {
                float f12 = typedArray.getFloat(19, aVar.f7938i);
                if (f12 >= 0.0f) {
                    aVar.f7938i = f12;
                    c();
                } else {
                    throw new IllegalArgumentException("Given invalid width ratio: " + f12);
                }
            }
            if (typedArray.hasValue(10)) {
                float f13 = typedArray.getFloat(10, aVar.f7939j);
                if (f13 >= 0.0f) {
                    aVar.f7939j = f13;
                    c();
                } else {
                    throw new IllegalArgumentException("Given invalid height ratio: " + f13);
                }
            }
            if (typedArray.hasValue(18)) {
                aVar.f7942m = typedArray.getFloat(18, aVar.f7942m);
                c();
            }
            return c();
        }

        public abstract T c();
    }

    public a() {
        new RectF();
        this.f7933c = 0;
        this.f7934d = -1;
        this.f7935e = 1291845631;
        this.f7936f = 0;
        this.f7937g = 0;
        this.h = 0;
        this.f7938i = 1.0f;
        this.f7939j = 1.0f;
        this.f7940k = 0.0f;
        this.f7941l = 0.5f;
        this.f7942m = 20.0f;
        this.f7943n = true;
        this.f7944o = true;
        this.f7945p = true;
        this.f7946q = -1;
        this.f7947r = 1;
        this.f7948s = 1000L;
    }

    /* compiled from: Shimmer.java */
    /* renamed from: com.facebook.shimmer.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0096a extends b<C0096a> {
        public C0096a() {
            this.f7950a.f7945p = true;
        }

        @Override // com.facebook.shimmer.a.b
        public final C0096a c() {
            return this;
        }
    }

    /* compiled from: Shimmer.java */
    /* loaded from: classes.dex */
    public static class c extends b<c> {
        public c() {
            this.f7950a.f7945p = false;
        }

        @Override // com.facebook.shimmer.a.b
        public final c b(TypedArray typedArray) {
            super.b(typedArray);
            boolean hasValue = typedArray.hasValue(2);
            a aVar = this.f7950a;
            if (hasValue) {
                aVar.f7935e = (typedArray.getColor(2, aVar.f7935e) & 16777215) | (aVar.f7935e & (-16777216));
            }
            if (typedArray.hasValue(12)) {
                aVar.f7934d = typedArray.getColor(12, aVar.f7934d);
            }
            return this;
        }

        @Override // com.facebook.shimmer.a.b
        public final c c() {
            return this;
        }
    }
}
