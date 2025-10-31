package kb;

import android.os.Parcel;
import android.os.Parcelable;
import kb.a;

/* compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* loaded from: classes.dex */
public final class g extends gb.a {
    public static final Parcelable.Creator<g> CREATOR = new e();

    /* renamed from: a, reason: collision with root package name */
    public final int f20812a;

    /* renamed from: b, reason: collision with root package name */
    public final String f20813b;

    /* renamed from: c, reason: collision with root package name */
    public final a.C0272a f20814c;

    public g(a.C0272a c0272a, String str, int i10) {
        this.f20812a = i10;
        this.f20813b = str;
        this.f20814c = c0272a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int r10 = gb.b.r(20293, parcel);
        gb.b.g(parcel, 1, this.f20812a);
        gb.b.m(parcel, 2, this.f20813b, false);
        gb.b.l(parcel, 3, this.f20814c, i10, false);
        gb.b.s(r10, parcel);
    }

    public g(a.C0272a c0272a, String str) {
        this.f20812a = 1;
        this.f20813b = str;
        this.f20814c = c0272a;
    }
}
