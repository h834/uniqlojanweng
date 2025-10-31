package tb;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.Arrays;

/* compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* loaded from: classes.dex */
public final class a extends gb.a {

    @NonNull
    public static final Parcelable.Creator<a> CREATOR = new r0();

    /* renamed from: a, reason: collision with root package name */
    public final j f31574a;

    /* renamed from: b, reason: collision with root package name */
    public final f1 f31575b;

    /* renamed from: c, reason: collision with root package name */
    public final q f31576c;

    /* renamed from: d, reason: collision with root package name */
    public final k1 f31577d;

    /* renamed from: e, reason: collision with root package name */
    public final u f31578e;

    /* renamed from: f, reason: collision with root package name */
    public final w f31579f;

    /* renamed from: i, reason: collision with root package name */
    public final h1 f31580i;

    /* renamed from: p, reason: collision with root package name */
    public final z f31581p;

    /* renamed from: q, reason: collision with root package name */
    public final k f31582q;

    /* renamed from: r, reason: collision with root package name */
    public final b0 f31583r;

    public a(j jVar, f1 f1Var, q qVar, k1 k1Var, u uVar, w wVar, h1 h1Var, z zVar, k kVar, b0 b0Var) {
        this.f31574a = jVar;
        this.f31576c = qVar;
        this.f31575b = f1Var;
        this.f31577d = k1Var;
        this.f31578e = uVar;
        this.f31579f = wVar;
        this.f31580i = h1Var;
        this.f31581p = zVar;
        this.f31582q = kVar;
        this.f31583r = b0Var;
    }

    public final boolean equals(@NonNull Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (!com.google.android.gms.common.internal.p.a(this.f31574a, aVar.f31574a) || !com.google.android.gms.common.internal.p.a(this.f31575b, aVar.f31575b) || !com.google.android.gms.common.internal.p.a(this.f31576c, aVar.f31576c) || !com.google.android.gms.common.internal.p.a(this.f31577d, aVar.f31577d) || !com.google.android.gms.common.internal.p.a(this.f31578e, aVar.f31578e) || !com.google.android.gms.common.internal.p.a(this.f31579f, aVar.f31579f) || !com.google.android.gms.common.internal.p.a(this.f31580i, aVar.f31580i) || !com.google.android.gms.common.internal.p.a(this.f31581p, aVar.f31581p) || !com.google.android.gms.common.internal.p.a(this.f31582q, aVar.f31582q) || !com.google.android.gms.common.internal.p.a(this.f31583r, aVar.f31583r)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f31574a, this.f31575b, this.f31576c, this.f31577d, this.f31578e, this.f31579f, this.f31580i, this.f31581p, this.f31582q, this.f31583r});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int r10 = gb.b.r(20293, parcel);
        gb.b.l(parcel, 2, this.f31574a, i10, false);
        gb.b.l(parcel, 3, this.f31575b, i10, false);
        gb.b.l(parcel, 4, this.f31576c, i10, false);
        gb.b.l(parcel, 5, this.f31577d, i10, false);
        gb.b.l(parcel, 6, this.f31578e, i10, false);
        gb.b.l(parcel, 7, this.f31579f, i10, false);
        gb.b.l(parcel, 8, this.f31580i, i10, false);
        gb.b.l(parcel, 9, this.f31581p, i10, false);
        gb.b.l(parcel, 10, this.f31582q, i10, false);
        gb.b.l(parcel, 11, this.f31583r, i10, false);
        gb.b.s(r10, parcel);
    }
}
