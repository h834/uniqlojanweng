package kb;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Map;
import kb.a;

/* compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* loaded from: classes.dex */
public final class f extends gb.a {
    public static final Parcelable.Creator<f> CREATOR = new j();

    /* renamed from: a, reason: collision with root package name */
    public final int f20809a;

    /* renamed from: b, reason: collision with root package name */
    public final String f20810b;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f20811c;

    public f(int i10, String str, ArrayList arrayList) {
        this.f20809a = i10;
        this.f20810b = str;
        this.f20811c = arrayList;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int r10 = gb.b.r(20293, parcel);
        gb.b.g(parcel, 1, this.f20809a);
        gb.b.m(parcel, 2, this.f20810b, false);
        gb.b.q(parcel, 3, this.f20811c, false);
        gb.b.s(r10, parcel);
    }

    public f(String str, Map map) {
        ArrayList arrayList;
        this.f20809a = 1;
        this.f20810b = str;
        if (map == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            for (String str2 : map.keySet()) {
                arrayList.add(new g((a.C0272a) map.get(str2), str2));
            }
        }
        this.f20811c = arrayList;
    }
}
