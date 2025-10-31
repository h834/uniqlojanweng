package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* loaded from: classes.dex */
public final class o extends gb.a {

    @NonNull
    public static final Parcelable.Creator<o> CREATOR = new h0();

    /* renamed from: a, reason: collision with root package name */
    public final int f8771a;

    /* renamed from: b, reason: collision with root package name */
    public final int f8772b;

    /* renamed from: c, reason: collision with root package name */
    public final int f8773c;

    /* renamed from: d, reason: collision with root package name */
    public final long f8774d;

    /* renamed from: e, reason: collision with root package name */
    public final long f8775e;

    /* renamed from: f, reason: collision with root package name */
    public final String f8776f;

    /* renamed from: i, reason: collision with root package name */
    public final String f8777i;

    /* renamed from: p, reason: collision with root package name */
    public final int f8778p;

    /* renamed from: q, reason: collision with root package name */
    public final int f8779q;

    public o(int i10, int i11, int i12, long j10, long j11, String str, String str2, int i13, int i14) {
        this.f8771a = i10;
        this.f8772b = i11;
        this.f8773c = i12;
        this.f8774d = j10;
        this.f8775e = j11;
        this.f8776f = str;
        this.f8777i = str2;
        this.f8778p = i13;
        this.f8779q = i14;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int r10 = gb.b.r(20293, parcel);
        gb.b.g(parcel, 1, this.f8771a);
        gb.b.g(parcel, 2, this.f8772b);
        gb.b.g(parcel, 3, this.f8773c);
        gb.b.j(parcel, 4, this.f8774d);
        gb.b.j(parcel, 5, this.f8775e);
        gb.b.m(parcel, 6, this.f8776f, false);
        gb.b.m(parcel, 7, this.f8777i, false);
        gb.b.g(parcel, 8, this.f8778p);
        gb.b.g(parcel, 9, this.f8779q);
        gb.b.s(r10, parcel);
    }
}
