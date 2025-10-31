package com.google.android.gms.internal.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.d;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.location.LocationRequest;
import java.util.List;

/* compiled from: com.google.android.gms:play-services-location@@20.0.0 */
/* loaded from: classes.dex */
public final class zzbg implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int x10 = SafeParcelReader.x(parcel);
        List list = zzbf.zza;
        LocationRequest locationRequest = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        boolean z10 = false;
        boolean z11 = false;
        boolean z12 = false;
        boolean z13 = false;
        boolean z14 = false;
        long j10 = Long.MAX_VALUE;
        while (parcel.dataPosition() < x10) {
            int readInt = parcel.readInt();
            char c10 = (char) readInt;
            if (c10 != 1) {
                switch (c10) {
                    case 5:
                        list = SafeParcelReader.j(parcel, readInt, d.CREATOR);
                        break;
                    case 6:
                        str = SafeParcelReader.f(readInt, parcel);
                        break;
                    case 7:
                        z10 = SafeParcelReader.l(readInt, parcel);
                        break;
                    case '\b':
                        z11 = SafeParcelReader.l(readInt, parcel);
                        break;
                    case '\t':
                        z12 = SafeParcelReader.l(readInt, parcel);
                        break;
                    case '\n':
                        str2 = SafeParcelReader.f(readInt, parcel);
                        break;
                    case 11:
                        z13 = SafeParcelReader.l(readInt, parcel);
                        break;
                    case '\f':
                        z14 = SafeParcelReader.l(readInt, parcel);
                        break;
                    case '\r':
                        str3 = SafeParcelReader.f(readInt, parcel);
                        break;
                    case 14:
                        j10 = SafeParcelReader.t(readInt, parcel);
                        break;
                    default:
                        SafeParcelReader.w(readInt, parcel);
                        break;
                }
            } else {
                locationRequest = (LocationRequest) SafeParcelReader.e(parcel, readInt, LocationRequest.CREATOR);
            }
        }
        SafeParcelReader.k(x10, parcel);
        return new zzbf(locationRequest, list, str, z10, z11, z12, str2, z13, z14, str3, j10);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new zzbf[i10];
    }
}
