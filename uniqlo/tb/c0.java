package tb;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* loaded from: classes.dex */
public final class c0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int x10 = SafeParcelReader.x(parcel);
        while (true) {
            byte[][] bArr = null;
            while (parcel.dataPosition() < x10) {
                int readInt = parcel.readInt();
                if (((char) readInt) != 1) {
                    SafeParcelReader.w(readInt, parcel);
                } else {
                    int v4 = SafeParcelReader.v(readInt, parcel);
                    int dataPosition = parcel.dataPosition();
                    if (v4 == 0) {
                        break;
                    }
                    int readInt2 = parcel.readInt();
                    byte[][] bArr2 = new byte[readInt2];
                    for (int i10 = 0; i10 < readInt2; i10++) {
                        bArr2[i10] = parcel.createByteArray();
                    }
                    parcel.setDataPosition(dataPosition + v4);
                    bArr = bArr2;
                }
            }
            SafeParcelReader.k(x10, parcel);
            return new b0(bArr);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new b0[i10];
    }
}
