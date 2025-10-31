package fb;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* loaded from: classes.dex */
public final class z extends gb.a {
    public static final Parcelable.Creator<z> CREATOR = new a0();

    /* renamed from: a, reason: collision with root package name */
    public final boolean f13723a;

    /* renamed from: b, reason: collision with root package name */
    public final String f13724b;

    /* renamed from: c, reason: collision with root package name */
    public final int f13725c;

    /* renamed from: d, reason: collision with root package name */
    public final int f13726d;

    public z(int i10, int i11, String str, boolean z10) {
        this.f13723a = z10;
        this.f13724b = str;
        this.f13725c = fe.b.s(i10) - 1;
        this.f13726d = fe.b.r(i11) - 1;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int r10 = gb.b.r(20293, parcel);
        gb.b.a(parcel, 1, this.f13723a);
        gb.b.m(parcel, 2, this.f13724b, false);
        gb.b.g(parcel, 3, this.f13725c);
        gb.b.g(parcel, 4, this.f13726d);
        gb.b.s(r10, parcel);
    }
}
