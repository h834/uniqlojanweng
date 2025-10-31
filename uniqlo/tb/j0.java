package tb;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* loaded from: classes.dex */
public final class j0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int x10 = SafeParcelReader.x(parcel);
        byte[] bArr = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        while (parcel.dataPosition() < x10) {
            int readInt = parcel.readInt();
            char c10 = (char) readInt;
            if (c10 != 2) {
                if (c10 != 3) {
                    if (c10 != 4) {
                        if (c10 != 5) {
                            SafeParcelReader.w(readInt, parcel);
                        } else {
                            str3 = SafeParcelReader.f(readInt, parcel);
                        }
                    } else {
                        str2 = SafeParcelReader.f(readInt, parcel);
                    }
                } else {
                    str = SafeParcelReader.f(readInt, parcel);
                }
            } else {
                bArr = SafeParcelReader.c(readInt, parcel);
            }
        }
        SafeParcelReader.k(x10, parcel);
        return new o(str, str2, str3, bArr);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new o[i10];
    }
}
