package yb;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.2 */
/* loaded from: classes.dex */
public final class f6 implements Parcelable.Creator<u5> {
    @Override // android.os.Parcelable.Creator
    public final u5 createFromParcel(Parcel parcel) {
        int x10 = SafeParcelReader.x(parcel);
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        Boolean bool = null;
        ArrayList arrayList = null;
        String str8 = null;
        String str9 = null;
        String str10 = null;
        long j10 = 0;
        long j11 = 0;
        long j12 = 0;
        long j13 = 0;
        long j14 = 0;
        long j15 = 0;
        long j16 = 0;
        boolean z10 = true;
        boolean z11 = true;
        boolean z12 = false;
        int i10 = 0;
        boolean z13 = false;
        boolean z14 = false;
        int i11 = 0;
        long j17 = -2147483648L;
        String str11 = "";
        String str12 = str11;
        String str13 = str12;
        String str14 = str13;
        int i12 = 100;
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
                    str3 = SafeParcelReader.f(readInt, parcel);
                    break;
                case 5:
                    str4 = SafeParcelReader.f(readInt, parcel);
                    break;
                case 6:
                    j10 = SafeParcelReader.t(readInt, parcel);
                    break;
                case 7:
                    j11 = SafeParcelReader.t(readInt, parcel);
                    break;
                case '\b':
                    str5 = SafeParcelReader.f(readInt, parcel);
                    break;
                case '\t':
                    z10 = SafeParcelReader.l(readInt, parcel);
                    break;
                case '\n':
                    z12 = SafeParcelReader.l(readInt, parcel);
                    break;
                case 11:
                    j17 = SafeParcelReader.t(readInt, parcel);
                    break;
                case '\f':
                    str6 = SafeParcelReader.f(readInt, parcel);
                    break;
                case '\r':
                    j12 = SafeParcelReader.t(readInt, parcel);
                    break;
                case 14:
                    j13 = SafeParcelReader.t(readInt, parcel);
                    break;
                case 15:
                    i10 = SafeParcelReader.r(readInt, parcel);
                    break;
                case 16:
                    z11 = SafeParcelReader.l(readInt, parcel);
                    break;
                case 17:
                case 20:
                case '!':
                default:
                    SafeParcelReader.w(readInt, parcel);
                    break;
                case 18:
                    z13 = SafeParcelReader.l(readInt, parcel);
                    break;
                case 19:
                    str7 = SafeParcelReader.f(readInt, parcel);
                    break;
                case 21:
                    bool = SafeParcelReader.m(readInt, parcel);
                    break;
                case 22:
                    j14 = SafeParcelReader.t(readInt, parcel);
                    break;
                case 23:
                    arrayList = SafeParcelReader.h(readInt, parcel);
                    break;
                case 24:
                    str8 = SafeParcelReader.f(readInt, parcel);
                    break;
                case 25:
                    str11 = SafeParcelReader.f(readInt, parcel);
                    break;
                case 26:
                    str12 = SafeParcelReader.f(readInt, parcel);
                    break;
                case 27:
                    str9 = SafeParcelReader.f(readInt, parcel);
                    break;
                case 28:
                    z14 = SafeParcelReader.l(readInt, parcel);
                    break;
                case 29:
                    j15 = SafeParcelReader.t(readInt, parcel);
                    break;
                case 30:
                    i12 = SafeParcelReader.r(readInt, parcel);
                    break;
                case 31:
                    str13 = SafeParcelReader.f(readInt, parcel);
                    break;
                case ' ':
                    i11 = SafeParcelReader.r(readInt, parcel);
                    break;
                case '\"':
                    j16 = SafeParcelReader.t(readInt, parcel);
                    break;
                case '#':
                    str10 = SafeParcelReader.f(readInt, parcel);
                    break;
                case '$':
                    str14 = SafeParcelReader.f(readInt, parcel);
                    break;
            }
        }
        SafeParcelReader.k(x10, parcel);
        return new u5(str, str2, str3, str4, j10, j11, str5, z10, z12, j17, str6, j12, j13, i10, z11, z13, str7, bool, j14, arrayList, str8, str11, str12, str9, z14, j15, i12, str13, i11, j16, str10, str14);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ u5[] newArray(int i10) {
        return new u5[i10];
    }
}
