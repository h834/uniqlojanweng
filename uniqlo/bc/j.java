package bc;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.j0;

/* compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* loaded from: classes.dex */
public final class j extends gb.a {
    public static final Parcelable.Creator<j> CREATOR = new k();

    /* renamed from: a, reason: collision with root package name */
    public final int f6699a;

    /* renamed from: b, reason: collision with root package name */
    public final j0 f6700b;

    public j(int i10, j0 j0Var) {
        this.f6699a = i10;
        this.f6700b = j0Var;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int r10 = gb.b.r(20293, parcel);
        gb.b.g(parcel, 1, this.f6699a);
        gb.b.l(parcel, 2, this.f6700b, i10, false);
        gb.b.s(r10, parcel);
    }
}
