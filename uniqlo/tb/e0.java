package tb;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* loaded from: classes.dex */
public final class e0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int x10 = SafeParcelReader.x(parcel);
        String str = null;
        String str2 = null;
        byte[] bArr = null;
        e eVar = null;
        d dVar = null;
        com.google.android.gms.fido.fido2.api.common.b bVar = null;
        b bVar2 = null;
        String str3 = null;
        while (parcel.dataPosition() < x10) {
            int readInt = parcel.readInt();
            switch ((char) readInt) {
                case 1:
                    str = SafeParcelReader.f(readInt, parcel);
                    break;
                case 2:
                    str2 = SafeParcelReader.f(readInt, parcel);
                    break;
                case 3:
                    bArr = SafeParcelReader.c(readInt, parcel);
                    break;
                case 4:
                    eVar = (e) SafeParcelReader.e(parcel, readInt, e.CREATOR);
                    break;
                case 5:
                    dVar = (d) SafeParcelReader.e(parcel, readInt, d.CREATOR);
                    break;
                case 6:
                    bVar = (com.google.android.gms.fido.fido2.api.common.b) SafeParcelReader.e(parcel, readInt, com.google.android.gms.fido.fido2.api.common.b.CREATOR);
                    break;
                case 7:
                    bVar2 = (b) SafeParcelReader.e(parcel, readInt, b.CREATOR);
                    break;
                case '\b':
                    str3 = SafeParcelReader.f(readInt, parcel);
                    break;
                default:
                    SafeParcelReader.w(readInt, parcel);
                    break;
            }
        }
        SafeParcelReader.k(x10, parcel);
        return new l(str, str2, bArr, eVar, dVar, bVar, bVar2, str3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new l[i10];
    }
}
