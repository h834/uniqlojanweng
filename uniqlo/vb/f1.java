package vb;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import com.google.android.gms.common.api.a;
import java.util.Arrays;

/* compiled from: com.google.android.gms:play-services-location@@20.0.0 */
/* loaded from: classes.dex */
public final class f1 extends gb.a {
    public static final Parcelable.Creator<f1> CREATOR = new g1();

    /* renamed from: a, reason: collision with root package name */
    public final boolean f33278a;

    /* renamed from: b, reason: collision with root package name */
    public final long f33279b;

    /* renamed from: c, reason: collision with root package name */
    public final float f33280c;

    /* renamed from: d, reason: collision with root package name */
    public final long f33281d;

    /* renamed from: e, reason: collision with root package name */
    public final int f33282e;

    public f1() {
        this(true, 50L, 0.0f, Long.MAX_VALUE, a.e.API_PRIORITY_OTHER);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f1)) {
            return false;
        }
        f1 f1Var = (f1) obj;
        if (this.f33278a == f1Var.f33278a && this.f33279b == f1Var.f33279b && Float.compare(this.f33280c, f1Var.f33280c) == 0 && this.f33281d == f1Var.f33281d && this.f33282e == f1Var.f33282e) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.f33278a), Long.valueOf(this.f33279b), Float.valueOf(this.f33280c), Long.valueOf(this.f33281d), Integer.valueOf(this.f33282e)});
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("DeviceOrientationRequest[mShouldUseMag=");
        sb2.append(this.f33278a);
        sb2.append(" mMinimumSamplingPeriodMs=");
        sb2.append(this.f33279b);
        sb2.append(" mSmallestAngleChangeRadians=");
        sb2.append(this.f33280c);
        long j10 = this.f33281d;
        if (j10 != Long.MAX_VALUE) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            sb2.append(" expireIn=");
            sb2.append(j10 - elapsedRealtime);
            sb2.append("ms");
        }
        int i10 = this.f33282e;
        if (i10 != Integer.MAX_VALUE) {
            sb2.append(" num=");
            sb2.append(i10);
        }
        sb2.append(']');
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int r10 = gb.b.r(20293, parcel);
        gb.b.a(parcel, 1, this.f33278a);
        gb.b.j(parcel, 2, this.f33279b);
        parcel.writeInt(262147);
        parcel.writeFloat(this.f33280c);
        gb.b.j(parcel, 4, this.f33281d);
        gb.b.g(parcel, 5, this.f33282e);
        gb.b.s(r10, parcel);
    }

    public f1(boolean z10, long j10, float f10, long j11, int i10) {
        this.f33278a = z10;
        this.f33279b = j10;
        this.f33280c = f10;
        this.f33281d = j11;
        this.f33282e = i10;
    }
}
