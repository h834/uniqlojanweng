package xa;

import ag.x;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.HashSet;

/* compiled from: com.google.android.gms:play-services-auth-base@@18.0.4 */
/* loaded from: classes.dex */
public final class h implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int x10 = SafeParcelReader.x(parcel);
        HashSet hashSet = new HashSet();
        i iVar = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        int i10 = 0;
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
                                str3 = SafeParcelReader.f(readInt, parcel);
                                hashSet.add(5);
                            }
                        } else {
                            str2 = SafeParcelReader.f(readInt, parcel);
                            hashSet.add(4);
                        }
                    } else {
                        str = SafeParcelReader.f(readInt, parcel);
                        hashSet.add(3);
                    }
                } else {
                    iVar = (i) SafeParcelReader.e(parcel, readInt, i.CREATOR);
                    hashSet.add(2);
                }
            } else {
                i10 = SafeParcelReader.r(readInt, parcel);
                hashSet.add(1);
            }
        }
        if (parcel.dataPosition() == x10) {
            return new g(hashSet, i10, iVar, str, str2, str3);
        }
        throw new SafeParcelReader.ParseException(x.f("Overread allowed size end=", x10), parcel);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new g[i10];
    }
}
