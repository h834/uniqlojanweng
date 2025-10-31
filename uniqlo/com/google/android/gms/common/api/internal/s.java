package com.google.android.gms.common.api.internal;

import androidx.annotation.NonNull;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.a.b;

/* compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* loaded from: classes.dex */
public abstract class s<A extends a.b, ResultT> {

    /* renamed from: a, reason: collision with root package name */
    public final fb.d[] f8627a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f8628b;

    /* renamed from: c, reason: collision with root package name */
    public final int f8629c;

    /* compiled from: com.google.android.gms:play-services-base@@18.4.0 */
    /* loaded from: classes.dex */
    public static class a<A extends a.b, ResultT> {

        /* renamed from: a, reason: collision with root package name */
        public p f8630a;

        /* renamed from: c, reason: collision with root package name */
        public fb.d[] f8632c;

        /* renamed from: b, reason: collision with root package name */
        public boolean f8631b = true;

        /* renamed from: d, reason: collision with root package name */
        public int f8633d = 0;

        @NonNull
        public final b1 a() {
            boolean z10;
            if (this.f8630a != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            com.google.android.gms.common.internal.r.a("execute parameter required", z10);
            return new b1(this, this.f8632c, this.f8631b, this.f8633d);
        }
    }

    public s(fb.d[] dVarArr, boolean z10, int i10) {
        this.f8627a = dVarArr;
        boolean z11 = false;
        if (dVarArr != null && z10) {
            z11 = true;
        }
        this.f8628b = z11;
        this.f8629c = i10;
    }
}
