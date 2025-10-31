package qe;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes2.dex */
public final class l extends pe.l {
    public static final Parcelable.Creator<l> CREATOR = new m();

    /* renamed from: a, reason: collision with root package name */
    public final List<pe.t> f28402a;

    /* renamed from: b, reason: collision with root package name */
    public final o f28403b;

    /* renamed from: c, reason: collision with root package name */
    public final String f28404c;

    /* renamed from: d, reason: collision with root package name */
    public final pe.o0 f28405d;

    /* renamed from: e, reason: collision with root package name */
    public final g f28406e;

    /* renamed from: f, reason: collision with root package name */
    public final List<pe.w> f28407f;

    public l(ArrayList arrayList, o oVar, String str, pe.o0 o0Var, g gVar, ArrayList arrayList2) {
        com.google.android.gms.common.internal.r.j(arrayList);
        this.f28402a = arrayList;
        com.google.android.gms.common.internal.r.j(oVar);
        this.f28403b = oVar;
        com.google.android.gms.common.internal.r.f(str);
        this.f28404c = str;
        this.f28405d = o0Var;
        this.f28406e = gVar;
        com.google.android.gms.common.internal.r.j(arrayList2);
        this.f28407f = arrayList2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int r10 = gb.b.r(20293, parcel);
        gb.b.q(parcel, 1, this.f28402a, false);
        gb.b.l(parcel, 2, this.f28403b, i10, false);
        gb.b.m(parcel, 3, this.f28404c, false);
        gb.b.l(parcel, 4, this.f28405d, i10, false);
        gb.b.l(parcel, 5, this.f28406e, i10, false);
        gb.b.q(parcel, 6, this.f28407f, false);
        gb.b.s(r10, parcel);
    }
}
