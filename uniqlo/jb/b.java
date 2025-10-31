package jb;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* loaded from: classes.dex */
public final class b extends gb.a {
    public static final Parcelable.Creator<b> CREATOR = new c();

    /* renamed from: a, reason: collision with root package name */
    public final int f17892a;

    /* renamed from: b, reason: collision with root package name */
    public final a f17893b;

    public b(int i10, a aVar) {
        this.f17892a = i10;
        this.f17893b = aVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int r10 = gb.b.r(20293, parcel);
        gb.b.g(parcel, 1, this.f17892a);
        gb.b.l(parcel, 2, this.f17893b, i10, false);
        gb.b.s(r10, parcel);
    }

    public b(a aVar) {
        this.f17892a = 1;
        this.f17893b = aVar;
    }
}
