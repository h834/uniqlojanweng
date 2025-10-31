package qe;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes2.dex */
public final class o extends pe.m {
    public static final Parcelable.Creator<o> CREATOR = new n();

    /* renamed from: a, reason: collision with root package name */
    public final String f28410a;

    /* renamed from: b, reason: collision with root package name */
    public String f28411b;

    /* renamed from: c, reason: collision with root package name */
    public List<pe.t> f28412c;

    /* renamed from: d, reason: collision with root package name */
    public List<pe.w> f28413d;

    /* renamed from: e, reason: collision with root package name */
    public final g f28414e;

    public o() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int r10 = gb.b.r(20293, parcel);
        gb.b.m(parcel, 1, this.f28410a, false);
        gb.b.m(parcel, 2, this.f28411b, false);
        gb.b.q(parcel, 3, this.f28412c, false);
        gb.b.q(parcel, 4, this.f28413d, false);
        gb.b.l(parcel, 5, this.f28414e, i10, false);
        gb.b.s(r10, parcel);
    }

    public o(String str, String str2, ArrayList arrayList, ArrayList arrayList2, g gVar) {
        this.f28410a = str;
        this.f28411b = str2;
        this.f28412c = arrayList;
        this.f28413d = arrayList2;
        this.f28414e = gVar;
    }
}
