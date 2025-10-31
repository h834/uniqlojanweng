package vb;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.Arrays;

/* compiled from: com.google.android.gms:play-services-location@@20.0.0 */
/* loaded from: classes.dex */
public final class b extends gb.a {

    @NonNull
    public static final Parcelable.Creator<b> CREATOR = new b1();

    /* renamed from: a, reason: collision with root package name */
    public final int f33265a;

    /* renamed from: b, reason: collision with root package name */
    public final int f33266b;

    public b(int i10, int i11) {
        this.f33265a = i10;
        this.f33266b = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (this.f33265a == bVar.f33265a && this.f33266b == bVar.f33266b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f33265a), Integer.valueOf(this.f33266b)});
    }

    @NonNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder(75);
        sb2.append("ActivityTransition [mActivityType=");
        sb2.append(this.f33265a);
        sb2.append(", mTransitionType=");
        sb2.append(this.f33266b);
        sb2.append(']');
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        com.google.android.gms.common.internal.r.j(parcel);
        int r10 = gb.b.r(20293, parcel);
        gb.b.g(parcel, 1, this.f33265a);
        gb.b.g(parcel, 2, this.f33266b);
        gb.b.s(r10, parcel);
    }
}
