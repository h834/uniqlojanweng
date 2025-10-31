package yb;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.2 */
/* loaded from: classes.dex */
public final class z extends gb.a {
    public static final Parcelable.Creator<z> CREATOR = new c0();

    /* renamed from: a, reason: collision with root package name */
    public final String f37456a;

    /* renamed from: b, reason: collision with root package name */
    public final y f37457b;

    /* renamed from: c, reason: collision with root package name */
    public final String f37458c;

    /* renamed from: d, reason: collision with root package name */
    public final long f37459d;

    public z(z zVar, long j10) {
        com.google.android.gms.common.internal.r.j(zVar);
        this.f37456a = zVar.f37456a;
        this.f37457b = zVar.f37457b;
        this.f37458c = zVar.f37458c;
        this.f37459d = j10;
    }

    public final String toString() {
        return "origin=" + this.f37458c + ",name=" + this.f37456a + ",params=" + String.valueOf(this.f37457b);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int r10 = gb.b.r(20293, parcel);
        gb.b.m(parcel, 2, this.f37456a, false);
        gb.b.l(parcel, 3, this.f37457b, i10, false);
        gb.b.m(parcel, 4, this.f37458c, false);
        gb.b.j(parcel, 5, this.f37459d);
        gb.b.s(r10, parcel);
    }

    public z(String str, y yVar, String str2, long j10) {
        this.f37456a = str;
        this.f37457b = yVar;
        this.f37458c = str2;
        this.f37459d = j10;
    }
}
