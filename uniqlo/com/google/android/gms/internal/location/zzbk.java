package com.google.android.gms.internal.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* compiled from: com.google.android.gms:play-services-location@@20.0.0 */
/* loaded from: classes.dex */
public final class zzbk implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int x10 = SafeParcelReader.x(parcel);
        String str = null;
        int i10 = 0;
        short s10 = 0;
        int i11 = 0;
        double d5 = 0.0d;
        double d10 = 0.0d;
        float f10 = 0.0f;
        long j10 = 0;
        int i12 = -1;
        while (parcel.dataPosition() < x10) {
            int readInt = parcel.readInt();
            switch ((char) readInt) {
                case 1:
                    str = SafeParcelReader.f(readInt, parcel);
                    break;
                case 2:
                    j10 = SafeParcelReader.t(readInt, parcel);
                    break;
                case 3:
                    SafeParcelReader.z(parcel, readInt, 4);
                    s10 = (short) parcel.readInt();
                    break;
                case 4:
                    d5 = SafeParcelReader.n(readInt, parcel);
                    break;
                case 5:
                    d10 = SafeParcelReader.n(readInt, parcel);
                    break;
                case 6:
                    SafeParcelReader.z(parcel, readInt, 4);
                    f10 = parcel.readFloat();
                    break;
                case 7:
                    i10 = SafeParcelReader.r(readInt, parcel);
                    break;
                case '\b':
                    i11 = SafeParcelReader.r(readInt, parcel);
                    break;
                case '\t':
                    i12 = SafeParcelReader.r(readInt, parcel);
                    break;
                default:
                    SafeParcelReader.w(readInt, parcel);
                    break;
            }
        }
        SafeParcelReader.k(x10, parcel);
        return new zzbj(str, i10, s10, d5, d10, f10, j10, i11, i12);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new zzbj[i10];
    }
}
