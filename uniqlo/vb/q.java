package vb;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: com.google.android.gms:play-services-location@@20.0.0 */
/* loaded from: classes.dex */
public final class q extends gb.a {

    @NonNull
    public static final Parcelable.Creator<q> CREATOR = new w0();

    /* renamed from: a, reason: collision with root package name */
    public final List f33307a;

    /* renamed from: b, reason: collision with root package name */
    public final int f33308b;

    public q(int i10, ArrayList arrayList) {
        this.f33307a = arrayList;
        this.f33308b = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        if (com.google.android.gms.common.internal.p.a(this.f33307a, qVar.f33307a) && this.f33308b == qVar.f33308b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f33307a, Integer.valueOf(this.f33308b)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        com.google.android.gms.common.internal.r.j(parcel);
        int r10 = gb.b.r(20293, parcel);
        gb.b.q(parcel, 1, this.f33307a, false);
        gb.b.g(parcel, 2, this.f33308b);
        gb.b.s(r10, parcel);
    }
}
