package vb;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.internal.location.zzbj;
import java.util.ArrayList;

/* compiled from: com.google.android.gms:play-services-location@@20.0.0 */
/* loaded from: classes.dex */
public final class z implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int x10 = SafeParcelReader.x(parcel);
        String str = "";
        String str2 = null;
        int i10 = 0;
        ArrayList arrayList = null;
        while (parcel.dataPosition() < x10) {
            int readInt = parcel.readInt();
            char c10 = (char) readInt;
            if (c10 != 1) {
                if (c10 != 2) {
                    if (c10 != 3) {
                        if (c10 != 4) {
                            SafeParcelReader.w(readInt, parcel);
                        } else {
                            str2 = SafeParcelReader.f(readInt, parcel);
                        }
                    } else {
                        str = SafeParcelReader.f(readInt, parcel);
                    }
                } else {
                    i10 = SafeParcelReader.r(readInt, parcel);
                }
            } else {
                arrayList = SafeParcelReader.j(parcel, readInt, zzbj.CREATOR);
            }
        }
        SafeParcelReader.k(x10, parcel);
        return new g(i10, str, str2, arrayList);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new g[i10];
    }
}
