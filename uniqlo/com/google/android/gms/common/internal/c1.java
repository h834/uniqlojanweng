package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* loaded from: classes.dex */
public final class c1 extends gb.a {
    public static final Parcelable.Creator<c1> CREATOR = new d1();

    /* renamed from: a, reason: collision with root package name */
    public final Bundle f8683a;

    /* renamed from: b, reason: collision with root package name */
    public final fb.d[] f8684b;

    /* renamed from: c, reason: collision with root package name */
    public final int f8685c;

    /* renamed from: d, reason: collision with root package name */
    public final f f8686d;

    public c1(Bundle bundle, fb.d[] dVarArr, int i10, f fVar) {
        this.f8683a = bundle;
        this.f8684b = dVarArr;
        this.f8685c = i10;
        this.f8686d = fVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int r10 = gb.b.r(20293, parcel);
        gb.b.c(parcel, 1, this.f8683a, false);
        gb.b.p(parcel, 2, this.f8684b, i10);
        gb.b.g(parcel, 3, this.f8685c);
        gb.b.l(parcel, 4, this.f8686d, i10, false);
        gb.b.s(r10, parcel);
    }

    public c1() {
    }
}
