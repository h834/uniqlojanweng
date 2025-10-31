package yb;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.2 */
/* loaded from: classes.dex */
public final class m5 extends gb.a {
    public static final Parcelable.Creator<m5> CREATOR = new l5();

    /* renamed from: a, reason: collision with root package name */
    public final String f37151a;

    /* renamed from: b, reason: collision with root package name */
    public final long f37152b;

    /* renamed from: c, reason: collision with root package name */
    public final int f37153c;

    public m5(String str, long j10, int i10) {
        this.f37151a = str;
        this.f37152b = j10;
        this.f37153c = i10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int r10 = gb.b.r(20293, parcel);
        gb.b.m(parcel, 1, this.f37151a, false);
        gb.b.j(parcel, 2, this.f37152b);
        gb.b.g(parcel, 3, this.f37153c);
        gb.b.s(r10, parcel);
    }
}
