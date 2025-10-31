package xa;

import ag.x;
import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.HashSet;

/* compiled from: com.google.android.gms:play-services-auth-base@@18.0.4 */
/* loaded from: classes.dex */
public final class j implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int x10 = SafeParcelReader.x(parcel);
        HashSet hashSet = new HashSet();
        int i10 = 0;
        String str = null;
        byte[] bArr = null;
        PendingIntent pendingIntent = null;
        a aVar = null;
        int i11 = 0;
        while (parcel.dataPosition() < x10) {
            int readInt = parcel.readInt();
            switch ((char) readInt) {
                case 1:
                    i11 = SafeParcelReader.r(readInt, parcel);
                    hashSet.add(1);
                    break;
                case 2:
                    str = SafeParcelReader.f(readInt, parcel);
                    hashSet.add(2);
                    break;
                case 3:
                    i10 = SafeParcelReader.r(readInt, parcel);
                    hashSet.add(3);
                    break;
                case 4:
                    bArr = SafeParcelReader.c(readInt, parcel);
                    hashSet.add(4);
                    break;
                case 5:
                    pendingIntent = (PendingIntent) SafeParcelReader.e(parcel, readInt, PendingIntent.CREATOR);
                    hashSet.add(5);
                    break;
                case 6:
                    aVar = (a) SafeParcelReader.e(parcel, readInt, a.CREATOR);
                    hashSet.add(6);
                    break;
                default:
                    SafeParcelReader.w(readInt, parcel);
                    break;
            }
        }
        if (parcel.dataPosition() == x10) {
            return new i(hashSet, i11, str, i10, bArr, pendingIntent, aVar);
        }
        throw new SafeParcelReader.ParseException(x.f("Overread allowed size end=", x10), parcel);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new i[i10];
    }
}
