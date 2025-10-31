package yb;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.2 */
/* loaded from: classes.dex */
public final class l5 implements Parcelable.Creator<m5> {
    @Override // android.os.Parcelable.Creator
    public final m5 createFromParcel(Parcel parcel) {
        int x10 = SafeParcelReader.x(parcel);
        String str = null;
        long j10 = 0;
        int i10 = 0;
        while (parcel.dataPosition() < x10) {
            int readInt = parcel.readInt();
            char c10 = (char) readInt;
            if (c10 != 1) {
                if (c10 != 2) {
                    if (c10 != 3) {
                        SafeParcelReader.w(readInt, parcel);
                    } else {
                        i10 = SafeParcelReader.r(readInt, parcel);
                    }
                } else {
                    j10 = SafeParcelReader.t(readInt, parcel);
                }
            } else {
                str = SafeParcelReader.f(readInt, parcel);
            }
        }
        SafeParcelReader.k(x10, parcel);
        return new m5(str, j10, i10);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ m5[] newArray(int i10) {
        return new m5[i10];
    }
}
