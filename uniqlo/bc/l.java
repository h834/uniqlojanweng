package bc;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.l0;

/* compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* loaded from: classes.dex */
public final class l extends gb.a {
    public static final Parcelable.Creator<l> CREATOR = new m();

    /* renamed from: a, reason: collision with root package name */
    public final int f6701a;

    /* renamed from: b, reason: collision with root package name */
    public final fb.b f6702b;

    /* renamed from: c, reason: collision with root package name */
    public final l0 f6703c;

    public l(int i10, fb.b bVar, l0 l0Var) {
        this.f6701a = i10;
        this.f6702b = bVar;
        this.f6703c = l0Var;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int r10 = gb.b.r(20293, parcel);
        gb.b.g(parcel, 1, this.f6701a);
        gb.b.l(parcel, 2, this.f6702b, i10, false);
        gb.b.l(parcel, 3, this.f6703c, i10, false);
        gb.b.s(r10, parcel);
    }
}
