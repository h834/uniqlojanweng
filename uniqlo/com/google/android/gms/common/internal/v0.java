package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* loaded from: classes.dex */
public final class v0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int x10 = SafeParcelReader.x(parcel);
        int i10 = 0;
        boolean z10 = false;
        boolean z11 = false;
        int i11 = 0;
        int i12 = 0;
        while (parcel.dataPosition() < x10) {
            int readInt = parcel.readInt();
            char c10 = (char) readInt;
            if (c10 != 1) {
                if (c10 != 2) {
                    if (c10 != 3) {
                        if (c10 != 4) {
                            if (c10 != 5) {
                                SafeParcelReader.w(readInt, parcel);
                            } else {
                                i12 = SafeParcelReader.r(readInt, parcel);
                            }
                        } else {
                            i11 = SafeParcelReader.r(readInt, parcel);
                        }
                    } else {
                        z11 = SafeParcelReader.l(readInt, parcel);
                    }
                } else {
                    z10 = SafeParcelReader.l(readInt, parcel);
                }
            } else {
                i10 = SafeParcelReader.r(readInt, parcel);
            }
        }
        SafeParcelReader.k(x10, parcel);
        return new t(i10, z10, z11, i11, i12);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new t[i10];
    }
}
