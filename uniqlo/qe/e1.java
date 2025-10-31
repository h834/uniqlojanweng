package qe;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes2.dex */
public final class e1 implements gb.c {
    public static final Parcelable.Creator<e1> CREATOR = new h1();

    /* renamed from: a, reason: collision with root package name */
    public final String f28348a;

    /* renamed from: b, reason: collision with root package name */
    public final String f28349b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f28350c;

    public e1(boolean z10) {
        this.f28350c = z10;
        this.f28349b = null;
        this.f28348a = null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int r10 = gb.b.r(20293, parcel);
        gb.b.m(parcel, 1, this.f28348a, false);
        gb.b.m(parcel, 2, this.f28349b, false);
        gb.b.a(parcel, 3, this.f28350c);
        gb.b.s(r10, parcel);
    }

    public e1(String str, String str2, boolean z10) {
        com.google.android.gms.common.internal.r.f(str);
        com.google.android.gms.common.internal.r.f(str2);
        this.f28348a = str;
        this.f28349b = str2;
        x.d(str2);
        this.f28350c = z10;
    }
}
