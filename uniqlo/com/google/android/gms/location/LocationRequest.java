package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.r;
import gb.a;
import gb.b;
import java.util.Arrays;
import vb.l0;

/* compiled from: com.google.android.gms:play-services-location@@20.0.0 */
/* loaded from: classes.dex */
public final class LocationRequest extends a implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<LocationRequest> CREATOR = new l0();

    /* renamed from: a, reason: collision with root package name */
    public int f8883a;

    /* renamed from: b, reason: collision with root package name */
    public long f8884b;

    /* renamed from: c, reason: collision with root package name */
    public long f8885c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f8886d;

    /* renamed from: e, reason: collision with root package name */
    public long f8887e;

    /* renamed from: f, reason: collision with root package name */
    public final int f8888f;

    /* renamed from: i, reason: collision with root package name */
    public final float f8889i;

    /* renamed from: p, reason: collision with root package name */
    public final long f8890p;

    /* renamed from: q, reason: collision with root package name */
    public final boolean f8891q;

    @Deprecated
    public LocationRequest() {
        this(102, 3600000L, 600000L, false, Long.MAX_VALUE, a.e.API_PRIORITY_OTHER, 0.0f, 0L, false);
    }

    @NonNull
    public final void X(long j10) {
        boolean z10;
        if (j10 >= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        r.c(z10, "illegal interval: %d", Long.valueOf(j10));
        this.f8884b = j10;
        if (!this.f8886d) {
            this.f8885c = (long) (j10 / 6.0d);
        }
    }

    @NonNull
    public final void Y(int i10) {
        boolean z10;
        if (i10 != 100 && i10 != 102 && i10 != 104) {
            if (i10 == 105) {
                i10 = 105;
            } else {
                z10 = false;
                r.c(z10, "illegal priority: %d", Integer.valueOf(i10));
                this.f8883a = i10;
            }
        }
        z10 = true;
        r.c(z10, "illegal priority: %d", Integer.valueOf(i10));
        this.f8883a = i10;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof LocationRequest) {
            LocationRequest locationRequest = (LocationRequest) obj;
            if (this.f8883a == locationRequest.f8883a) {
                long j10 = this.f8884b;
                long j11 = locationRequest.f8884b;
                if (j10 == j11 && this.f8885c == locationRequest.f8885c && this.f8886d == locationRequest.f8886d && this.f8887e == locationRequest.f8887e && this.f8888f == locationRequest.f8888f && this.f8889i == locationRequest.f8889i) {
                    long j12 = this.f8890p;
                    if (j12 >= j10) {
                        j10 = j12;
                    }
                    long j13 = locationRequest.f8890p;
                    if (j13 >= j11) {
                        j11 = j13;
                    }
                    if (j10 == j11 && this.f8891q == locationRequest.f8891q) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f8883a), Long.valueOf(this.f8884b), Float.valueOf(this.f8889i), Long.valueOf(this.f8890p)});
    }

    @NonNull
    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("Request[");
        int i10 = this.f8883a;
        if (i10 != 100) {
            if (i10 != 102) {
                if (i10 != 104) {
                    if (i10 != 105) {
                        str = "???";
                    } else {
                        str = "PRIORITY_NO_POWER";
                    }
                } else {
                    str = "PRIORITY_LOW_POWER";
                }
            } else {
                str = "PRIORITY_BALANCED_POWER_ACCURACY";
            }
        } else {
            str = "PRIORITY_HIGH_ACCURACY";
        }
        sb2.append(str);
        if (this.f8883a != 105) {
            sb2.append(" requested=");
            sb2.append(this.f8884b);
            sb2.append("ms");
        }
        sb2.append(" fastest=");
        sb2.append(this.f8885c);
        sb2.append("ms");
        long j10 = this.f8884b;
        long j11 = this.f8890p;
        if (j11 > j10) {
            sb2.append(" maxWait=");
            sb2.append(j11);
            sb2.append("ms");
        }
        float f10 = this.f8889i;
        if (f10 > 0.0f) {
            sb2.append(" smallestDisplacement=");
            sb2.append(f10);
            sb2.append("m");
        }
        long j12 = this.f8887e;
        if (j12 != Long.MAX_VALUE) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            sb2.append(" expireIn=");
            sb2.append(j12 - elapsedRealtime);
            sb2.append("ms");
        }
        int i11 = this.f8888f;
        if (i11 != Integer.MAX_VALUE) {
            sb2.append(" num=");
            sb2.append(i11);
        }
        sb2.append(']');
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int r10 = b.r(20293, parcel);
        b.g(parcel, 1, this.f8883a);
        b.j(parcel, 2, this.f8884b);
        b.j(parcel, 3, this.f8885c);
        b.a(parcel, 4, this.f8886d);
        b.j(parcel, 5, this.f8887e);
        b.g(parcel, 6, this.f8888f);
        parcel.writeInt(262151);
        parcel.writeFloat(this.f8889i);
        b.j(parcel, 8, this.f8890p);
        b.a(parcel, 9, this.f8891q);
        b.s(r10, parcel);
    }

    public LocationRequest(int i10, long j10, long j11, boolean z10, long j12, int i11, float f10, long j13, boolean z11) {
        this.f8883a = i10;
        this.f8884b = j10;
        this.f8885c = j11;
        this.f8886d = z10;
        this.f8887e = j12;
        this.f8888f = i11;
        this.f8889i = f10;
        this.f8890p = j13;
        this.f8891q = z11;
    }
}
