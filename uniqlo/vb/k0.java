package vb;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.location.LocationAvailability;

/* compiled from: com.google.android.gms:play-services-location@@20.0.0 */
/* loaded from: classes.dex */
public final class k0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int x10 = SafeParcelReader.x(parcel);
        int i10 = 1000;
        int i11 = 1;
        int i12 = 1;
        long j10 = 0;
        s0[] s0VarArr = null;
        while (parcel.dataPosition() < x10) {
            int readInt = parcel.readInt();
            switch ((char) readInt) {
                case 1:
                    i11 = SafeParcelReader.r(readInt, parcel);
                    break;
                case 2:
                    i12 = SafeParcelReader.r(readInt, parcel);
                    break;
                case 3:
                    j10 = SafeParcelReader.t(readInt, parcel);
                    break;
                case 4:
                    i10 = SafeParcelReader.r(readInt, parcel);
                    break;
                case 5:
                    s0VarArr = (s0[]) SafeParcelReader.i(parcel, readInt, s0.CREATOR);
                    break;
                case 6:
                    SafeParcelReader.l(readInt, parcel);
                    break;
                default:
                    SafeParcelReader.w(readInt, parcel);
                    break;
            }
        }
        SafeParcelReader.k(x10, parcel);
        return new LocationAvailability(i10, i11, i12, j10, s0VarArr);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new LocationAvailability[i10];
    }
}
