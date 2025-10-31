package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.k;

/* compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* loaded from: classes.dex */
public final class l0 extends gb.a {
    public static final Parcelable.Creator<l0> CREATOR = new m0();

    /* renamed from: a, reason: collision with root package name */
    public final int f8757a;

    /* renamed from: b, reason: collision with root package name */
    public final IBinder f8758b;

    /* renamed from: c, reason: collision with root package name */
    public final fb.b f8759c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f8760d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f8761e;

    public l0(int i10, IBinder iBinder, fb.b bVar, boolean z10, boolean z11) {
        this.f8757a = i10;
        this.f8758b = iBinder;
        this.f8759c = bVar;
        this.f8760d = z10;
        this.f8761e = z11;
    }

    public final boolean equals(Object obj) {
        Object m1Var;
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l0)) {
            return false;
        }
        l0 l0Var = (l0) obj;
        if (this.f8759c.equals(l0Var.f8759c)) {
            Object obj2 = null;
            IBinder iBinder = this.f8758b;
            if (iBinder == null) {
                m1Var = null;
            } else {
                int i10 = k.a.f8755a;
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                if (queryLocalInterface instanceof k) {
                    m1Var = (k) queryLocalInterface;
                } else {
                    m1Var = new m1(iBinder);
                }
            }
            IBinder iBinder2 = l0Var.f8758b;
            if (iBinder2 != null) {
                int i11 = k.a.f8755a;
                IInterface queryLocalInterface2 = iBinder2.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                if (queryLocalInterface2 instanceof k) {
                    obj2 = (k) queryLocalInterface2;
                } else {
                    obj2 = new m1(iBinder2);
                }
            }
            if (p.a(m1Var, obj2)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int r10 = gb.b.r(20293, parcel);
        gb.b.g(parcel, 1, this.f8757a);
        gb.b.f(parcel, 2, this.f8758b);
        gb.b.l(parcel, 3, this.f8759c, i10, false);
        gb.b.a(parcel, 4, this.f8760d);
        gb.b.a(parcel, 5, this.f8761e);
        gb.b.s(r10, parcel);
    }
}
