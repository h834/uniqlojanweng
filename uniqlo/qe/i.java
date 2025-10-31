package qe;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.internal.p002firebaseauthapi.zzagl;
import java.util.ArrayList;

/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes2.dex */
public final class i implements Parcelable.Creator<g> {
    @Override // android.os.Parcelable.Creator
    public final g createFromParcel(Parcel parcel) {
        int x10 = SafeParcelReader.x(parcel);
        zzagl zzaglVar = null;
        i1 i1Var = null;
        String str = null;
        String str2 = null;
        ArrayList arrayList = null;
        ArrayList arrayList2 = null;
        String str3 = null;
        Boolean bool = null;
        h hVar = null;
        pe.o0 o0Var = null;
        z zVar = null;
        ArrayList arrayList3 = null;
        boolean z10 = false;
        while (parcel.dataPosition() < x10) {
            int readInt = parcel.readInt();
            switch ((char) readInt) {
                case 1:
                    zzaglVar = (zzagl) SafeParcelReader.e(parcel, readInt, zzagl.CREATOR);
                    break;
                case 2:
                    i1Var = (i1) SafeParcelReader.e(parcel, readInt, i1.CREATOR);
                    break;
                case 3:
                    str = SafeParcelReader.f(readInt, parcel);
                    break;
                case 4:
                    str2 = SafeParcelReader.f(readInt, parcel);
                    break;
                case 5:
                    arrayList = SafeParcelReader.j(parcel, readInt, i1.CREATOR);
                    break;
                case 6:
                    arrayList2 = SafeParcelReader.h(readInt, parcel);
                    break;
                case 7:
                    str3 = SafeParcelReader.f(readInt, parcel);
                    break;
                case '\b':
                    bool = SafeParcelReader.m(readInt, parcel);
                    break;
                case '\t':
                    hVar = (h) SafeParcelReader.e(parcel, readInt, h.CREATOR);
                    break;
                case '\n':
                    z10 = SafeParcelReader.l(readInt, parcel);
                    break;
                case 11:
                    o0Var = (pe.o0) SafeParcelReader.e(parcel, readInt, pe.o0.CREATOR);
                    break;
                case '\f':
                    zVar = (z) SafeParcelReader.e(parcel, readInt, z.CREATOR);
                    break;
                case '\r':
                    arrayList3 = SafeParcelReader.j(parcel, readInt, pe.f0.CREATOR);
                    break;
                default:
                    SafeParcelReader.w(readInt, parcel);
                    break;
            }
        }
        SafeParcelReader.k(x10, parcel);
        return new g(zzaglVar, i1Var, str, str2, arrayList, arrayList2, str3, bool, hVar, z10, o0Var, zVar, arrayList3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ g[] newArray(int i10) {
        return new g[i10];
    }
}
