package com.google.android.material.carousel;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: KeylineState.java */
/* loaded from: classes2.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final float f9135a;

    /* renamed from: b, reason: collision with root package name */
    public final List<C0117b> f9136b;

    /* renamed from: c, reason: collision with root package name */
    public final int f9137c;

    /* renamed from: d, reason: collision with root package name */
    public final int f9138d;

    /* compiled from: KeylineState.java */
    /* loaded from: classes2.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final float f9139a;

        /* renamed from: b, reason: collision with root package name */
        public final float f9140b;

        /* renamed from: d, reason: collision with root package name */
        public C0117b f9142d;

        /* renamed from: e, reason: collision with root package name */
        public C0117b f9143e;

        /* renamed from: c, reason: collision with root package name */
        public final ArrayList f9141c = new ArrayList();

        /* renamed from: f, reason: collision with root package name */
        public int f9144f = -1;

        /* renamed from: g, reason: collision with root package name */
        public int f9145g = -1;
        public float h = 0.0f;

        /* renamed from: i, reason: collision with root package name */
        public int f9146i = -1;

        public a(float f10, float f11) {
            this.f9139a = f10;
            this.f9140b = f11;
        }

        @NonNull
        public final void a(float f10, float f11, float f12, boolean z10, boolean z11) {
            float f13;
            float f14 = f12 / 2.0f;
            float f15 = f10 - f14;
            float f16 = f14 + f10;
            float f17 = this.f9140b;
            if (f16 > f17) {
                f13 = Math.abs(f16 - Math.max(f16 - f12, f17));
            } else {
                f13 = 0.0f;
                if (f15 < 0.0f) {
                    f13 = Math.abs(f15 - Math.min(f15 + f12, 0.0f));
                }
            }
            b(f10, f11, f12, z10, z11, f13);
        }

        @NonNull
        public final void b(float f10, float f11, float f12, boolean z10, boolean z11, float f13) {
            if (f12 <= 0.0f) {
                return;
            }
            ArrayList arrayList = this.f9141c;
            if (z11) {
                if (!z10) {
                    int i10 = this.f9146i;
                    if (i10 != -1 && i10 != 0) {
                        throw new IllegalArgumentException("Anchor keylines must be either the first or last keyline.");
                    }
                    this.f9146i = arrayList.size();
                } else {
                    throw new IllegalArgumentException("Anchor keylines cannot be focal.");
                }
            }
            C0117b c0117b = new C0117b(Float.MIN_VALUE, f10, f11, f12, z11, f13);
            if (z10) {
                if (this.f9142d == null) {
                    this.f9142d = c0117b;
                    this.f9144f = arrayList.size();
                }
                if (this.f9145g != -1 && arrayList.size() - this.f9145g > 1) {
                    throw new IllegalArgumentException("Keylines marked as focal must be placed next to each other. There cannot be non-focal keylines between focal keylines.");
                }
                if (f12 == this.f9142d.f9150d) {
                    this.f9143e = c0117b;
                    this.f9145g = arrayList.size();
                } else {
                    throw new IllegalArgumentException("Keylines that are marked as focal must all have the same masked item size.");
                }
            } else {
                if (this.f9142d == null && f12 < this.h) {
                    throw new IllegalArgumentException("Keylines before the first focal keyline must be ordered by incrementing masked item size.");
                }
                if (this.f9143e != null && f12 > this.h) {
                    throw new IllegalArgumentException("Keylines after the last focal keyline must be ordered by decreasing masked item size.");
                }
            }
            this.h = f12;
            arrayList.add(c0117b);
        }

        @NonNull
        public final void c(float f10, float f11, float f12, int i10, boolean z10) {
            if (i10 > 0 && f12 > 0.0f) {
                for (int i11 = 0; i11 < i10; i11++) {
                    a((i11 * f12) + f10, f11, f12, z10, false);
                }
            }
        }

        @NonNull
        public final b d() {
            if (this.f9142d != null) {
                ArrayList arrayList = new ArrayList();
                int i10 = 0;
                while (true) {
                    ArrayList arrayList2 = this.f9141c;
                    int size = arrayList2.size();
                    float f10 = this.f9139a;
                    if (i10 < size) {
                        C0117b c0117b = (C0117b) arrayList2.get(i10);
                        arrayList.add(new C0117b((i10 * f10) + (this.f9142d.f9148b - (this.f9144f * f10)), c0117b.f9148b, c0117b.f9149c, c0117b.f9150d, c0117b.f9151e, c0117b.f9152f));
                        i10++;
                    } else {
                        return new b(f10, arrayList, this.f9144f, this.f9145g);
                    }
                }
            } else {
                throw new IllegalStateException("There must be a keyline marked as focal.");
            }
        }
    }

    /* compiled from: KeylineState.java */
    /* renamed from: com.google.android.material.carousel.b$b, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0117b {

        /* renamed from: a, reason: collision with root package name */
        public final float f9147a;

        /* renamed from: b, reason: collision with root package name */
        public final float f9148b;

        /* renamed from: c, reason: collision with root package name */
        public final float f9149c;

        /* renamed from: d, reason: collision with root package name */
        public final float f9150d;

        /* renamed from: e, reason: collision with root package name */
        public final boolean f9151e;

        /* renamed from: f, reason: collision with root package name */
        public final float f9152f;

        public C0117b(float f10, float f11, float f12, float f13, boolean z10, float f14) {
            this.f9147a = f10;
            this.f9148b = f11;
            this.f9149c = f12;
            this.f9150d = f13;
            this.f9151e = z10;
            this.f9152f = f14;
        }
    }

    public b(float f10, ArrayList arrayList, int i10, int i11) {
        this.f9135a = f10;
        this.f9136b = Collections.unmodifiableList(arrayList);
        this.f9137c = i10;
        this.f9138d = i11;
    }

    public final C0117b a() {
        return this.f9136b.get(this.f9137c);
    }

    public final C0117b b() {
        return this.f9136b.get(0);
    }

    public final C0117b c() {
        return this.f9136b.get(this.f9138d);
    }

    public final C0117b d() {
        return this.f9136b.get(r0.size() - 1);
    }
}
