package tb;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* loaded from: classes.dex */
public final class x0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int x10 = SafeParcelReader.x(parcel);
        byte[] bArr = null;
        byte[] bArr2 = null;
        byte[] bArr3 = null;
        byte[] bArr4 = null;
        byte[] bArr5 = null;
        while (parcel.dataPosition() < x10) {
            int readInt = parcel.readInt();
            char c10 = (char) readInt;
            if (c10 != 2) {
                if (c10 != 3) {
                    if (c10 != 4) {
                        if (c10 != 5) {
                            if (c10 != 6) {
                                SafeParcelReader.w(readInt, parcel);
                            } else {
                                bArr5 = SafeParcelReader.c(readInt, parcel);
                            }
                        } else {
                            bArr4 = SafeParcelReader.c(readInt, parcel);
                        }
                    } else {
                        bArr3 = SafeParcelReader.c(readInt, parcel);
                    }
                } else {
                    bArr2 = SafeParcelReader.c(readInt, parcel);
                }
            } else {
                bArr = SafeParcelReader.c(readInt, parcel);
            }
        }
        SafeParcelReader.k(x10, parcel);
        return new d(bArr, bArr2, bArr3, bArr4, bArr5);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new d[i10];
    }
}
