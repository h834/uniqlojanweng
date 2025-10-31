package wb;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.maps.model.LatLng;

/* compiled from: com.google.android.gms:play-services-maps@@18.0.0 */
/* loaded from: classes.dex */
public final class g implements Parcelable.Creator<LatLng> {
    @Override // android.os.Parcelable.Creator
    public final LatLng createFromParcel(Parcel parcel) {
        int x10 = SafeParcelReader.x(parcel);
        double d5 = 0.0d;
        double d10 = 0.0d;
        while (parcel.dataPosition() < x10) {
            int readInt = parcel.readInt();
            char c10 = (char) readInt;
            if (c10 != 2) {
                if (c10 != 3) {
                    SafeParcelReader.w(readInt, parcel);
                } else {
                    d10 = SafeParcelReader.n(readInt, parcel);
                }
            } else {
                d5 = SafeParcelReader.n(readInt, parcel);
            }
        }
        SafeParcelReader.k(x10, parcel);
        return new LatLng(d5, d10);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ LatLng[] newArray(int i10) {
        return new LatLng[i10];
    }
}
