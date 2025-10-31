package qe;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes2.dex */
public final class z extends gb.a {
    public static final Parcelable.Creator<z> CREATOR = new y();

    /* renamed from: a, reason: collision with root package name */
    public final List<pe.t> f28456a;

    /* renamed from: b, reason: collision with root package name */
    public final List<pe.w> f28457b;

    public z(ArrayList arrayList, ArrayList arrayList2) {
        this.f28456a = arrayList == null ? new ArrayList() : arrayList;
        this.f28457b = arrayList2 == null ? new ArrayList() : arrayList2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int r10 = gb.b.r(20293, parcel);
        gb.b.q(parcel, 1, this.f28456a, false);
        gb.b.q(parcel, 2, this.f28457b, false);
        gb.b.s(r10, parcel);
    }
}
