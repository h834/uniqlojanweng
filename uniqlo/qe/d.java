package qe;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes2.dex */
public final class d implements Parcelable.Creator<g1> {
    @Override // android.os.Parcelable.Creator
    public final g1 createFromParcel(Parcel parcel) {
        int x10 = SafeParcelReader.x(parcel);
        g gVar = null;
        e1 e1Var = null;
        pe.o0 o0Var = null;
        while (parcel.dataPosition() < x10) {
            int readInt = parcel.readInt();
            char c10 = (char) readInt;
            if (c10 != 1) {
                if (c10 != 2) {
                    if (c10 != 3) {
                        SafeParcelReader.w(readInt, parcel);
                    } else {
                        o0Var = (pe.o0) SafeParcelReader.e(parcel, readInt, pe.o0.CREATOR);
                    }
                } else {
                    e1Var = (e1) SafeParcelReader.e(parcel, readInt, e1.CREATOR);
                }
            } else {
                gVar = (g) SafeParcelReader.e(parcel, readInt, g.CREATOR);
            }
        }
        SafeParcelReader.k(x10, parcel);
        return new g1(gVar, e1Var, o0Var);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ g1[] newArray(int i10) {
        return new g1[i10];
    }
}
