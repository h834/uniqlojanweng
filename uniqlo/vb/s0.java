package vb;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: com.google.android.gms:play-services-location@@20.0.0 */
@Deprecated
/* loaded from: classes.dex */
public final class s0 extends gb.a {
    public static final Parcelable.Creator<s0> CREATOR = new t0();

    /* renamed from: a, reason: collision with root package name */
    public final int f33310a;

    /* renamed from: b, reason: collision with root package name */
    public final int f33311b;

    /* renamed from: c, reason: collision with root package name */
    public final long f33312c;

    /* renamed from: d, reason: collision with root package name */
    public final long f33313d;

    public s0(long j10, int i10, int i11, long j11) {
        this.f33310a = i10;
        this.f33311b = i11;
        this.f33312c = j10;
        this.f33313d = j11;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof s0) {
            s0 s0Var = (s0) obj;
            if (this.f33310a == s0Var.f33310a && this.f33311b == s0Var.f33311b && this.f33312c == s0Var.f33312c && this.f33313d == s0Var.f33313d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f33311b), Integer.valueOf(this.f33310a), Long.valueOf(this.f33313d), Long.valueOf(this.f33312c)});
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(147);
        sb2.append("NetworkLocationStatus: Wifi status: ");
        sb2.append(this.f33310a);
        sb2.append(" Cell status: ");
        sb2.append(this.f33311b);
        sb2.append(" elapsed time NS: ");
        sb2.append(this.f33313d);
        sb2.append(" system time ms: ");
        sb2.append(this.f33312c);
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int r10 = gb.b.r(20293, parcel);
        gb.b.g(parcel, 1, this.f33310a);
        gb.b.g(parcel, 2, this.f33311b);
        gb.b.j(parcel, 3, this.f33312c);
        gb.b.j(parcel, 4, this.f33313d);
        gb.b.s(r10, parcel);
    }
}
