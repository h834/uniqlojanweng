package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.facebook.stetho.websocket.CloseCodes;
import com.google.android.gms.common.internal.ReflectedParcelable;
import gb.a;
import gb.b;
import java.util.Arrays;
import vb.k0;
import vb.s0;

/* compiled from: com.google.android.gms:play-services-location@@20.0.0 */
/* loaded from: classes.dex */
public final class LocationAvailability extends a implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<LocationAvailability> CREATOR;

    /* renamed from: a, reason: collision with root package name */
    public final int f8878a;

    /* renamed from: b, reason: collision with root package name */
    public final int f8879b;

    /* renamed from: c, reason: collision with root package name */
    public final long f8880c;

    /* renamed from: d, reason: collision with root package name */
    public final int f8881d;

    /* renamed from: e, reason: collision with root package name */
    public final s0[] f8882e;

    static {
        new LocationAvailability(0, 1, 1, 0L, null);
        new LocationAvailability(CloseCodes.NORMAL_CLOSURE, 1, 1, 0L, null);
        CREATOR = new k0();
    }

    public LocationAvailability(int i10, int i11, int i12, long j10, s0[] s0VarArr) {
        this.f8881d = i10 < 1000 ? 0 : CloseCodes.NORMAL_CLOSURE;
        this.f8878a = i11;
        this.f8879b = i12;
        this.f8880c = j10;
        this.f8882e = s0VarArr;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof LocationAvailability) {
            LocationAvailability locationAvailability = (LocationAvailability) obj;
            if (this.f8878a == locationAvailability.f8878a && this.f8879b == locationAvailability.f8879b && this.f8880c == locationAvailability.f8880c && this.f8881d == locationAvailability.f8881d && Arrays.equals(this.f8882e, locationAvailability.f8882e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f8881d)});
    }

    @NonNull
    public final String toString() {
        boolean z10;
        if (this.f8881d < 1000) {
            z10 = true;
        } else {
            z10 = false;
        }
        StringBuilder sb2 = new StringBuilder(27);
        sb2.append("LocationAvailability[");
        sb2.append(z10);
        sb2.append("]");
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int r10 = b.r(20293, parcel);
        boolean z10 = true;
        b.g(parcel, 1, this.f8878a);
        b.g(parcel, 2, this.f8879b);
        b.j(parcel, 3, this.f8880c);
        int i11 = this.f8881d;
        b.g(parcel, 4, i11);
        b.p(parcel, 5, this.f8882e, i10);
        if (i11 >= 1000) {
            z10 = false;
        }
        b.a(parcel, 6, z10);
        b.s(r10, parcel);
    }
}
