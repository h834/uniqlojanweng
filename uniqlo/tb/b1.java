package tb;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* loaded from: classes.dex */
public final class b1 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int x10 = SafeParcelReader.x(parcel);
        com.google.android.gms.fido.fido2.api.common.d dVar = null;
        Uri uri = null;
        byte[] bArr = null;
        while (parcel.dataPosition() < x10) {
            int readInt = parcel.readInt();
            char c10 = (char) readInt;
            if (c10 != 2) {
                if (c10 != 3) {
                    if (c10 != 4) {
                        SafeParcelReader.w(readInt, parcel);
                    } else {
                        bArr = SafeParcelReader.c(readInt, parcel);
                    }
                } else {
                    uri = (Uri) SafeParcelReader.e(parcel, readInt, Uri.CREATOR);
                }
            } else {
                dVar = (com.google.android.gms.fido.fido2.api.common.d) SafeParcelReader.e(parcel, readInt, com.google.android.gms.fido.fido2.api.common.d.CREATOR);
            }
        }
        SafeParcelReader.k(x10, parcel);
        return new f(dVar, uri, bArr);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new f[i10];
    }
}
