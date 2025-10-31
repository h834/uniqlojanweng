package tb;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* loaded from: classes.dex */
public final class q0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int x10 = SafeParcelReader.x(parcel);
        r rVar = null;
        t0 t0Var = null;
        c cVar = null;
        v0 v0Var = null;
        while (parcel.dataPosition() < x10) {
            int readInt = parcel.readInt();
            char c10 = (char) readInt;
            if (c10 != 1) {
                if (c10 != 2) {
                    if (c10 != 3) {
                        if (c10 != 4) {
                            SafeParcelReader.w(readInt, parcel);
                        } else {
                            v0Var = (v0) SafeParcelReader.e(parcel, readInt, v0.CREATOR);
                        }
                    } else {
                        cVar = (c) SafeParcelReader.e(parcel, readInt, c.CREATOR);
                    }
                } else {
                    t0Var = (t0) SafeParcelReader.e(parcel, readInt, t0.CREATOR);
                }
            } else {
                rVar = (r) SafeParcelReader.e(parcel, readInt, r.CREATOR);
            }
        }
        SafeParcelReader.k(x10, parcel);
        return new b(rVar, t0Var, cVar, v0Var);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new b[i10];
    }
}
