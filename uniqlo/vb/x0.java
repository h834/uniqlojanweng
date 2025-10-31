package vb;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: com.google.android.gms:play-services-location@@20.0.0 */
/* loaded from: classes.dex */
public final class x0 extends gb.a {
    public static final Parcelable.Creator<x0> CREATOR = new y0();

    /* renamed from: a, reason: collision with root package name */
    public final int f33326a;

    /* renamed from: b, reason: collision with root package name */
    public final int f33327b;

    /* renamed from: c, reason: collision with root package name */
    public final int f33328c;

    /* renamed from: d, reason: collision with root package name */
    public final int f33329d;

    public x0(int i10, int i11, int i12, int i13) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        if (i10 >= 0 && i10 <= 23) {
            z10 = true;
        } else {
            z10 = false;
        }
        com.google.android.gms.common.internal.r.l("Start hour must be in range [0, 23].", z10);
        if (i11 >= 0 && i11 <= 59) {
            z11 = true;
        } else {
            z11 = false;
        }
        com.google.android.gms.common.internal.r.l("Start minute must be in range [0, 59].", z11);
        if (i12 >= 0 && i12 <= 23) {
            z12 = true;
        } else {
            z12 = false;
        }
        com.google.android.gms.common.internal.r.l("End hour must be in range [0, 23].", z12);
        if (i13 >= 0 && i13 <= 59) {
            z13 = true;
        } else {
            z13 = false;
        }
        com.google.android.gms.common.internal.r.l("End minute must be in range [0, 59].", z13);
        com.google.android.gms.common.internal.r.l("Parameters can't be all 0.", ((i10 + i11) + i12) + i13 > 0);
        this.f33326a = i10;
        this.f33327b = i11;
        this.f33328c = i12;
        this.f33329d = i13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x0)) {
            return false;
        }
        x0 x0Var = (x0) obj;
        if (this.f33326a == x0Var.f33326a && this.f33327b == x0Var.f33327b && this.f33328c == x0Var.f33328c && this.f33329d == x0Var.f33329d) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f33326a), Integer.valueOf(this.f33327b), Integer.valueOf(this.f33328c), Integer.valueOf(this.f33329d)});
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(117);
        sb2.append("UserPreferredSleepWindow [startHour=");
        sb2.append(this.f33326a);
        sb2.append(", startMinute=");
        sb2.append(this.f33327b);
        sb2.append(", endHour=");
        sb2.append(this.f33328c);
        sb2.append(", endMinute=");
        sb2.append(this.f33329d);
        sb2.append(']');
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        com.google.android.gms.common.internal.r.j(parcel);
        int r10 = gb.b.r(20293, parcel);
        gb.b.g(parcel, 1, this.f33326a);
        gb.b.g(parcel, 2, this.f33327b);
        gb.b.g(parcel, 3, this.f33328c);
        gb.b.g(parcel, 4, this.f33329d);
        gb.b.s(r10, parcel);
    }
}
