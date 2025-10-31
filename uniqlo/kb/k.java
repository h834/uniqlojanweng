package kb;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* loaded from: classes.dex */
public final class k implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int x10 = SafeParcelReader.x(parcel);
        int i10 = 0;
        Parcel parcel2 = null;
        h hVar = null;
        while (parcel.dataPosition() < x10) {
            int readInt = parcel.readInt();
            char c10 = (char) readInt;
            if (c10 != 1) {
                if (c10 != 2) {
                    if (c10 != 3) {
                        SafeParcelReader.w(readInt, parcel);
                    } else {
                        hVar = (h) SafeParcelReader.e(parcel, readInt, h.CREATOR);
                    }
                } else {
                    int v4 = SafeParcelReader.v(readInt, parcel);
                    int dataPosition = parcel.dataPosition();
                    if (v4 == 0) {
                        parcel2 = null;
                    } else {
                        Parcel obtain = Parcel.obtain();
                        obtain.appendFrom(parcel, dataPosition, v4);
                        parcel.setDataPosition(dataPosition + v4);
                        parcel2 = obtain;
                    }
                }
            } else {
                i10 = SafeParcelReader.r(readInt, parcel);
            }
        }
        SafeParcelReader.k(x10, parcel);
        return new c(i10, parcel2, hVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new c[i10];
    }
}
