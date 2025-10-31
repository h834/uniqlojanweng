package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.p;
import com.google.android.gms.common.internal.r;
import gb.a;
import gb.b;
import java.util.Arrays;
import wb.f;

/* compiled from: com.google.android.gms:play-services-maps@@18.0.0 */
/* loaded from: classes.dex */
public final class LatLngBounds extends a implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<LatLngBounds> CREATOR = new f();

    /* renamed from: a, reason: collision with root package name */
    @NonNull
    public final LatLng f8896a;

    /* renamed from: b, reason: collision with root package name */
    @NonNull
    public final LatLng f8897b;

    public LatLngBounds(@NonNull LatLng latLng, @NonNull LatLng latLng2) {
        boolean z10;
        if (latLng != null) {
            if (latLng2 != null) {
                double d5 = latLng2.f8894a;
                double d10 = latLng.f8894a;
                if (d5 >= d10) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                r.c(z10, "southern latitude exceeds northern latitude (%s > %s)", Double.valueOf(d10), Double.valueOf(d5));
                this.f8896a = latLng;
                this.f8897b = latLng2;
                return;
            }
            throw new NullPointerException("northeast must not be null.");
        }
        throw new NullPointerException("southwest must not be null.");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LatLngBounds)) {
            return false;
        }
        LatLngBounds latLngBounds = (LatLngBounds) obj;
        if (this.f8896a.equals(latLngBounds.f8896a) && this.f8897b.equals(latLngBounds.f8897b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f8896a, this.f8897b});
    }

    @NonNull
    public final String toString() {
        p.a aVar = new p.a(this);
        aVar.a(this.f8896a, "southwest");
        aVar.a(this.f8897b, "northeast");
        return aVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int r10 = b.r(20293, parcel);
        b.l(parcel, 2, this.f8896a, i10, false);
        b.l(parcel, 3, this.f8897b, i10, false);
        b.s(r10, parcel);
    }
}
