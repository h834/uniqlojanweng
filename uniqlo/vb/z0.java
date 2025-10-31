package vb;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.WorkSource;

/* compiled from: com.google.android.gms:play-services-location@@20.0.0 */
/* loaded from: classes.dex */
public final class z0 extends gb.a {
    public static final Parcelable.Creator<z0> CREATOR = new a1();

    /* renamed from: a, reason: collision with root package name */
    public final long f33330a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f33331b;

    /* renamed from: c, reason: collision with root package name */
    public final WorkSource f33332c;

    /* renamed from: d, reason: collision with root package name */
    public final String f33333d;

    /* renamed from: e, reason: collision with root package name */
    public final int[] f33334e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f33335f;

    /* renamed from: i, reason: collision with root package name */
    public final String f33336i;

    /* renamed from: p, reason: collision with root package name */
    public final long f33337p;

    /* renamed from: q, reason: collision with root package name */
    public final String f33338q;

    public z0(long j10, boolean z10, WorkSource workSource, String str, int[] iArr, boolean z11, String str2, long j11, String str3) {
        this.f33330a = j10;
        this.f33331b = z10;
        this.f33332c = workSource;
        this.f33333d = str;
        this.f33334e = iArr;
        this.f33335f = z11;
        this.f33336i = str2;
        this.f33337p = j11;
        this.f33338q = str3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        com.google.android.gms.common.internal.r.j(parcel);
        int r10 = gb.b.r(20293, parcel);
        gb.b.j(parcel, 1, this.f33330a);
        gb.b.a(parcel, 2, this.f33331b);
        gb.b.l(parcel, 3, this.f33332c, i10, false);
        gb.b.m(parcel, 4, this.f33333d, false);
        gb.b.h(parcel, 5, this.f33334e, false);
        gb.b.a(parcel, 6, this.f33335f);
        gb.b.m(parcel, 7, this.f33336i, false);
        gb.b.j(parcel, 8, this.f33337p);
        gb.b.m(parcel, 9, this.f33338q, false);
        gb.b.s(r10, parcel);
    }
}
