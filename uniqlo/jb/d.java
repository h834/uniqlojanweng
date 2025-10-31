package jb;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* loaded from: classes.dex */
public final class d extends gb.a {
    public static final Parcelable.Creator<d> CREATOR = new f();

    /* renamed from: a, reason: collision with root package name */
    public final int f17894a;

    /* renamed from: b, reason: collision with root package name */
    public final String f17895b;

    /* renamed from: c, reason: collision with root package name */
    public final int f17896c;

    public d(int i10, String str, int i11) {
        this.f17894a = i10;
        this.f17895b = str;
        this.f17896c = i11;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int r10 = gb.b.r(20293, parcel);
        gb.b.g(parcel, 1, this.f17894a);
        gb.b.m(parcel, 2, this.f17895b, false);
        gb.b.g(parcel, 3, this.f17896c);
        gb.b.s(r10, parcel);
    }

    public d(String str, int i10) {
        this.f17894a = 1;
        this.f17895b = str;
        this.f17896c = i10;
    }
}
