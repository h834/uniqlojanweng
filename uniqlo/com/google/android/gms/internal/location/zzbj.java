package com.google.android.gms.internal.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.stetho.websocket.CloseCodes;
import com.google.android.gms.common.util.VisibleForTesting;
import gb.a;
import gb.b;
import java.util.Locale;
import vb.f;

/* compiled from: com.google.android.gms:play-services-location@@20.0.0 */
@VisibleForTesting
/* loaded from: classes.dex */
public final class zzbj extends a implements f {
    public static final Parcelable.Creator<zzbj> CREATOR = new zzbk();
    private final String zza;
    private final long zzb;
    private final short zzc;
    private final double zzd;
    private final double zze;
    private final float zzf;
    private final int zzg;
    private final int zzh;
    private final int zzi;

    public zzbj(String str, int i10, short s10, double d5, double d10, float f10, long j10, int i11, int i12) {
        String str2;
        if (str != null && str.length() <= 100) {
            if (f10 > 0.0f) {
                if (d5 <= 90.0d && d5 >= -90.0d) {
                    if (d10 <= 180.0d && d10 >= -180.0d) {
                        int i13 = i10 & 7;
                        if (i13 != 0) {
                            this.zzc = s10;
                            this.zza = str;
                            this.zzd = d5;
                            this.zze = d10;
                            this.zzf = f10;
                            this.zzb = j10;
                            this.zzg = i13;
                            this.zzh = i11;
                            this.zzi = i12;
                            return;
                        }
                        StringBuilder sb2 = new StringBuilder(46);
                        sb2.append("No supported transition specified: ");
                        sb2.append(i10);
                        throw new IllegalArgumentException(sb2.toString());
                    }
                    StringBuilder sb3 = new StringBuilder(43);
                    sb3.append("invalid longitude: ");
                    sb3.append(d10);
                    throw new IllegalArgumentException(sb3.toString());
                }
                StringBuilder sb4 = new StringBuilder(42);
                sb4.append("invalid latitude: ");
                sb4.append(d5);
                throw new IllegalArgumentException(sb4.toString());
            }
            StringBuilder sb5 = new StringBuilder(31);
            sb5.append("invalid radius: ");
            sb5.append(f10);
            throw new IllegalArgumentException(sb5.toString());
        }
        String valueOf = String.valueOf(str);
        if (valueOf.length() != 0) {
            str2 = "requestId is null or too long: ".concat(valueOf);
        } else {
            str2 = new String("requestId is null or too long: ");
        }
        throw new IllegalArgumentException(str2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzbj) {
            zzbj zzbjVar = (zzbj) obj;
            if (this.zzf == zzbjVar.zzf && this.zzd == zzbjVar.zzd && this.zze == zzbjVar.zze && this.zzc == zzbjVar.zzc) {
                return true;
            }
        }
        return false;
    }

    public final long getExpirationTime() {
        return this.zzb;
    }

    public final double getLatitude() {
        return this.zzd;
    }

    public final int getLoiteringDelay() {
        return this.zzi;
    }

    public final double getLongitude() {
        return this.zze;
    }

    public final int getNotificationResponsiveness() {
        return this.zzh;
    }

    public final float getRadius() {
        return this.zzf;
    }

    public final String getRequestId() {
        return this.zza;
    }

    public final int getTransitionTypes() {
        return this.zzg;
    }

    public final int hashCode() {
        long doubleToLongBits = Double.doubleToLongBits(this.zzd);
        long doubleToLongBits2 = Double.doubleToLongBits(this.zze);
        return ((((Float.floatToIntBits(this.zzf) + ((((((int) (doubleToLongBits ^ (doubleToLongBits >>> 32))) + 31) * 31) + ((int) (doubleToLongBits2 ^ (doubleToLongBits2 >>> 32)))) * 31)) * 31) + this.zzc) * 31) + this.zzg;
    }

    public final String toString() {
        String str;
        Locale locale = Locale.US;
        Object[] objArr = new Object[9];
        short s10 = this.zzc;
        if (s10 != -1) {
            if (s10 != 1) {
                str = "UNKNOWN";
            } else {
                str = "CIRCLE";
            }
        } else {
            str = "INVALID";
        }
        objArr[0] = str;
        objArr[1] = this.zza.replaceAll("\\p{C}", "?");
        objArr[2] = Integer.valueOf(this.zzg);
        objArr[3] = Double.valueOf(this.zzd);
        objArr[4] = Double.valueOf(this.zze);
        objArr[5] = Float.valueOf(this.zzf);
        objArr[6] = Integer.valueOf(this.zzh / CloseCodes.NORMAL_CLOSURE);
        objArr[7] = Integer.valueOf(this.zzi);
        objArr[8] = Long.valueOf(this.zzb);
        return String.format(locale, "Geofence[%s id:%s transitions:%d %.6f, %.6f %.0fm, resp=%ds, dwell=%dms, @%d]", objArr);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int r10 = b.r(20293, parcel);
        b.m(parcel, 1, this.zza, false);
        b.j(parcel, 2, this.zzb);
        short s10 = this.zzc;
        parcel.writeInt(262147);
        parcel.writeInt(s10);
        double d5 = this.zzd;
        parcel.writeInt(524292);
        parcel.writeDouble(d5);
        double d10 = this.zze;
        parcel.writeInt(524293);
        parcel.writeDouble(d10);
        float f10 = this.zzf;
        parcel.writeInt(262150);
        parcel.writeFloat(f10);
        b.g(parcel, 7, this.zzg);
        b.g(parcel, 8, this.zzh);
        b.g(parcel, 9, this.zzi);
        b.s(r10, parcel);
    }
}
