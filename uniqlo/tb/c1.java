package tb;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* loaded from: classes.dex */
public final class c1 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int x10 = SafeParcelReader.x(parcel);
        m mVar = null;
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
                mVar = (m) SafeParcelReader.e(parcel, readInt, m.CREATOR);
            }
        }
        SafeParcelReader.k(x10, parcel);
        return new g(mVar, uri, bArr);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new g[i10];
    }
}
