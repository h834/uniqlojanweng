package yb;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.2 */
/* loaded from: classes.dex */
public final class c implements Parcelable.Creator<d> {
    @Override // android.os.Parcelable.Creator
    public final d createFromParcel(Parcel parcel) {
        int x10 = SafeParcelReader.x(parcel);
        String str = null;
        String str2 = null;
        z5 z5Var = null;
        String str3 = null;
        z zVar = null;
        z zVar2 = null;
        z zVar3 = null;
        long j10 = 0;
        long j11 = 0;
        long j12 = 0;
        boolean z10 = false;
        while (parcel.dataPosition() < x10) {
            int readInt = parcel.readInt();
            switch ((char) readInt) {
                case 2:
                    str = SafeParcelReader.f(readInt, parcel);
                    break;
                case 3:
                    str2 = SafeParcelReader.f(readInt, parcel);
                    break;
                case 4:
                    z5Var = (z5) SafeParcelReader.e(parcel, readInt, z5.CREATOR);
                    break;
                case 5:
                    j10 = SafeParcelReader.t(readInt, parcel);
                    break;
                case 6:
                    z10 = SafeParcelReader.l(readInt, parcel);
                    break;
                case 7:
                    str3 = SafeParcelReader.f(readInt, parcel);
                    break;
                case '\b':
                    zVar = (z) SafeParcelReader.e(parcel, readInt, z.CREATOR);
                    break;
                case '\t':
                    j11 = SafeParcelReader.t(readInt, parcel);
                    break;
                case '\n':
                    zVar2 = (z) SafeParcelReader.e(parcel, readInt, z.CREATOR);
                    break;
                case 11:
                    j12 = SafeParcelReader.t(readInt, parcel);
                    break;
                case '\f':
                    zVar3 = (z) SafeParcelReader.e(parcel, readInt, z.CREATOR);
                    break;
                default:
                    SafeParcelReader.w(readInt, parcel);
                    break;
            }
        }
        SafeParcelReader.k(x10, parcel);
        return new d(str, str2, z5Var, j10, z10, str3, zVar, j11, zVar2, j12, zVar3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ d[] newArray(int i10) {
        return new d[i10];
    }
}
