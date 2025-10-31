package tb;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* loaded from: classes.dex */
public final class z0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int x10 = SafeParcelReader.x(parcel);
        int i10 = 0;
        String str = null;
        int i11 = 0;
        while (parcel.dataPosition() < x10) {
            int readInt = parcel.readInt();
            char c10 = (char) readInt;
            if (c10 != 2) {
                if (c10 != 3) {
                    if (c10 != 4) {
                        SafeParcelReader.w(readInt, parcel);
                    } else {
                        i11 = SafeParcelReader.r(readInt, parcel);
                    }
                } else {
                    str = SafeParcelReader.f(readInt, parcel);
                }
            } else {
                i10 = SafeParcelReader.r(readInt, parcel);
            }
        }
        SafeParcelReader.k(x10, parcel);
        return new com.google.android.gms.fido.fido2.api.common.b(i10, str, i11);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new com.google.android.gms.fido.fido2.api.common.b[i10];
    }
}
