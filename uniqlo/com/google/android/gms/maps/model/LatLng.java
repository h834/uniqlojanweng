package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.ReflectedParcelable;
import gb.a;
import gb.b;
import wb.g;

/* compiled from: com.google.android.gms:play-services-maps@@18.0.0 */
/* loaded from: classes.dex */
public final class LatLng extends a implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<LatLng> CREATOR = new g();

    /* renamed from: a, reason: collision with root package name */
    public final double f8894a;

    /* renamed from: b, reason: collision with root package name */
    public final double f8895b;

    public LatLng(double d5, double d10) {
        if (d10 >= -180.0d && d10 < 180.0d) {
            this.f8895b = d10;
        } else {
            this.f8895b = ((((d10 - 180.0d) % 360.0d) + 360.0d) % 360.0d) - 180.0d;
        }
        this.f8894a = Math.max(-90.0d, Math.min(90.0d, d5));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LatLng)) {
            return false;
        }
        LatLng latLng = (LatLng) obj;
        if (Double.doubleToLongBits(this.f8894a) == Double.doubleToLongBits(latLng.f8894a) && Double.doubleToLongBits(this.f8895b) == Double.doubleToLongBits(latLng.f8895b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        long doubleToLongBits = Double.doubleToLongBits(this.f8894a);
        long doubleToLongBits2 = Double.doubleToLongBits(this.f8895b);
        return ((((int) (doubleToLongBits ^ (doubleToLongBits >>> 32))) + 31) * 31) + ((int) (doubleToLongBits2 ^ (doubleToLongBits2 >>> 32)));
    }

    @NonNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder(60);
        sb2.append("lat/lng: (");
        sb2.append(this.f8894a);
        sb2.append(",");
        sb2.append(this.f8895b);
        sb2.append(")");
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int r10 = b.r(20293, parcel);
        parcel.writeInt(524290);
        parcel.writeDouble(this.f8894a);
        parcel.writeInt(524291);
        parcel.writeDouble(this.f8895b);
        b.s(r10, parcel);
    }
}
