package qe;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import java.util.List;

/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes2.dex */
public final class g1 implements gb.c {
    public static final Parcelable.Creator<g1> CREATOR = new d();

    /* renamed from: a, reason: collision with root package name */
    @NonNull
    public final g f28375a;

    /* renamed from: b, reason: collision with root package name */
    public final e1 f28376b;

    /* renamed from: c, reason: collision with root package name */
    public final pe.o0 f28377c;

    public g1(g gVar) {
        com.google.android.gms.common.internal.r.j(gVar);
        this.f28375a = gVar;
        List<i1> list = gVar.f28366e;
        this.f28376b = null;
        for (int i10 = 0; i10 < list.size(); i10++) {
            if (!TextUtils.isEmpty(list.get(i10).f28390p)) {
                this.f28376b = new e1(list.get(i10).f28384b, list.get(i10).f28390p, gVar.f28371r);
            }
        }
        if (this.f28376b == null) {
            this.f28376b = new e1(gVar.f28371r);
        }
        this.f28377c = gVar.f28372s;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int r10 = gb.b.r(20293, parcel);
        gb.b.l(parcel, 1, this.f28375a, i10, false);
        gb.b.l(parcel, 2, this.f28376b, i10, false);
        gb.b.l(parcel, 3, this.f28377c, i10, false);
        gb.b.s(r10, parcel);
    }

    public g1(@NonNull g gVar, e1 e1Var, pe.o0 o0Var) {
        this.f28375a = gVar;
        this.f28376b = e1Var;
        this.f28377c = o0Var;
    }
}
