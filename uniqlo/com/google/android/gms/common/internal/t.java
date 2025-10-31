package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* loaded from: classes.dex */
public final class t extends gb.a {

    @NonNull
    public static final Parcelable.Creator<t> CREATOR = new v0();

    /* renamed from: a, reason: collision with root package name */
    public final int f8788a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f8789b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f8790c;

    /* renamed from: d, reason: collision with root package name */
    public final int f8791d;

    /* renamed from: e, reason: collision with root package name */
    public final int f8792e;

    public t(int i10, boolean z10, boolean z11, int i11, int i12) {
        this.f8788a = i10;
        this.f8789b = z10;
        this.f8790c = z11;
        this.f8791d = i11;
        this.f8792e = i12;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int r10 = gb.b.r(20293, parcel);
        gb.b.g(parcel, 1, this.f8788a);
        gb.b.a(parcel, 2, this.f8789b);
        gb.b.a(parcel, 3, this.f8790c);
        gb.b.g(parcel, 4, this.f8791d);
        gb.b.g(parcel, 5, this.f8792e);
        gb.b.s(r10, parcel);
    }
}
