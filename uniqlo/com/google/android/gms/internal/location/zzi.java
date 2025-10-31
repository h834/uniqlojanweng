package com.google.android.gms.internal.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.d;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.List;
import vb.f1;

/* compiled from: com.google.android.gms:play-services-location@@20.0.0 */
/* loaded from: classes.dex */
public final class zzi implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int x10 = SafeParcelReader.x(parcel);
        f1 f1Var = zzh.zzb;
        List list = zzh.zza;
        String str = null;
        while (parcel.dataPosition() < x10) {
            int readInt = parcel.readInt();
            char c10 = (char) readInt;
            if (c10 != 1) {
                if (c10 != 2) {
                    if (c10 != 3) {
                        SafeParcelReader.w(readInt, parcel);
                    } else {
                        str = SafeParcelReader.f(readInt, parcel);
                    }
                } else {
                    list = SafeParcelReader.j(parcel, readInt, d.CREATOR);
                }
            } else {
                f1Var = (f1) SafeParcelReader.e(parcel, readInt, f1.CREATOR);
            }
        }
        SafeParcelReader.k(x10, parcel);
        return new zzh(f1Var, list, str);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new zzh[i10];
    }
}
