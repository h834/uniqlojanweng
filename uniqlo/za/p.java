package za;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import za.b;

/* compiled from: com.google.android.gms:play-services-auth@@20.7.0 */
/* loaded from: classes.dex */
public final class p implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int x10 = SafeParcelReader.x(parcel);
        b.d dVar = null;
        b.a aVar = null;
        String str = null;
        b.c cVar = null;
        b.C0546b c0546b = null;
        boolean z10 = false;
        int i10 = 0;
        while (parcel.dataPosition() < x10) {
            int readInt = parcel.readInt();
            switch ((char) readInt) {
                case 1:
                    dVar = (b.d) SafeParcelReader.e(parcel, readInt, b.d.CREATOR);
                    break;
                case 2:
                    aVar = (b.a) SafeParcelReader.e(parcel, readInt, b.a.CREATOR);
                    break;
                case 3:
                    str = SafeParcelReader.f(readInt, parcel);
                    break;
                case 4:
                    z10 = SafeParcelReader.l(readInt, parcel);
                    break;
                case 5:
                    i10 = SafeParcelReader.r(readInt, parcel);
                    break;
                case 6:
                    cVar = (b.c) SafeParcelReader.e(parcel, readInt, b.c.CREATOR);
                    break;
                case 7:
                    c0546b = (b.C0546b) SafeParcelReader.e(parcel, readInt, b.C0546b.CREATOR);
                    break;
                default:
                    SafeParcelReader.w(readInt, parcel);
                    break;
            }
        }
        SafeParcelReader.k(x10, parcel);
        return new b(dVar, aVar, str, z10, i10, cVar, c0546b);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new b[i10];
    }
}
