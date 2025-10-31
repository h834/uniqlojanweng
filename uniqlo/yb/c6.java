package yb;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.2 */
/* loaded from: classes.dex */
public final class c6 implements Parcelable.Creator<z5> {
    @Override // android.os.Parcelable.Creator
    public final z5 createFromParcel(Parcel parcel) {
        int x10 = SafeParcelReader.x(parcel);
        int i10 = 0;
        String str = null;
        Long l10 = null;
        Float f10 = null;
        String str2 = null;
        String str3 = null;
        Double d5 = null;
        long j10 = 0;
        while (parcel.dataPosition() < x10) {
            int readInt = parcel.readInt();
            switch ((char) readInt) {
                case 1:
                    i10 = SafeParcelReader.r(readInt, parcel);
                    break;
                case 2:
                    str = SafeParcelReader.f(readInt, parcel);
                    break;
                case 3:
                    j10 = SafeParcelReader.t(readInt, parcel);
                    break;
                case 4:
                    l10 = SafeParcelReader.u(readInt, parcel);
                    break;
                case 5:
                    f10 = SafeParcelReader.p(readInt, parcel);
                    break;
                case 6:
                    str2 = SafeParcelReader.f(readInt, parcel);
                    break;
                case 7:
                    str3 = SafeParcelReader.f(readInt, parcel);
                    break;
                case '\b':
                    d5 = SafeParcelReader.o(readInt, parcel);
                    break;
                default:
                    SafeParcelReader.w(readInt, parcel);
                    break;
            }
        }
        SafeParcelReader.k(x10, parcel);
        return new z5(i10, str, j10, l10, f10, str2, str3, d5);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ z5[] newArray(int i10) {
        return new z5[i10];
    }
}
