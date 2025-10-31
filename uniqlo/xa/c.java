package xa;

import ag.x;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: com.google.android.gms:play-services-auth-base@@18.0.4 */
/* loaded from: classes.dex */
public final class c implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int x10 = SafeParcelReader.x(parcel);
        HashSet hashSet = new HashSet();
        int i10 = 0;
        ArrayList arrayList = null;
        e eVar = null;
        int i11 = 0;
        while (parcel.dataPosition() < x10) {
            int readInt = parcel.readInt();
            char c10 = (char) readInt;
            if (c10 != 1) {
                if (c10 != 2) {
                    if (c10 != 3) {
                        if (c10 != 4) {
                            SafeParcelReader.w(readInt, parcel);
                        } else {
                            eVar = (e) SafeParcelReader.e(parcel, readInt, e.CREATOR);
                            hashSet.add(4);
                        }
                    } else {
                        i10 = SafeParcelReader.r(readInt, parcel);
                        hashSet.add(3);
                    }
                } else {
                    arrayList = SafeParcelReader.j(parcel, readInt, g.CREATOR);
                    hashSet.add(2);
                }
            } else {
                i11 = SafeParcelReader.r(readInt, parcel);
                hashSet.add(1);
            }
        }
        if (parcel.dataPosition() == x10) {
            return new b(hashSet, i11, arrayList, i10, eVar);
        }
        throw new SafeParcelReader.ParseException(x.f("Overread allowed size end=", x10), parcel);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new b[i10];
    }
}
