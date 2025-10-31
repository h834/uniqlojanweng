package kb;

import a2.p;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.r;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kb.a;

/* compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* loaded from: classes.dex */
public final class h extends gb.a {
    public static final Parcelable.Creator<h> CREATOR = new i();

    /* renamed from: a, reason: collision with root package name */
    public final int f20815a;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f20816b;

    /* renamed from: c, reason: collision with root package name */
    public final String f20817c;

    public h(int i10, String str, ArrayList arrayList) {
        this.f20815a = i10;
        HashMap hashMap = new HashMap();
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            f fVar = (f) arrayList.get(i11);
            String str2 = fVar.f20810b;
            HashMap hashMap2 = new HashMap();
            ArrayList arrayList2 = fVar.f20811c;
            r.j(arrayList2);
            int size2 = arrayList2.size();
            for (int i12 = 0; i12 < size2; i12++) {
                g gVar = (g) arrayList2.get(i12);
                hashMap2.put(gVar.f20813b, gVar.f20814c);
            }
            hashMap.put(str2, hashMap2);
        }
        this.f20816b = hashMap;
        r.j(str);
        this.f20817c = str;
        Iterator it = hashMap.keySet().iterator();
        while (it.hasNext()) {
            Map map = (Map) hashMap.get((String) it.next());
            Iterator it2 = map.keySet().iterator();
            while (it2.hasNext()) {
                ((a.C0272a) map.get((String) it2.next())).f20800r = this;
            }
        }
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        HashMap hashMap = this.f20816b;
        for (String str : hashMap.keySet()) {
            sb2.append(str);
            sb2.append(":\n");
            Map map = (Map) hashMap.get(str);
            for (String str2 : map.keySet()) {
                p.q(sb2, "  ", str2, ": ");
                sb2.append(map.get(str2));
            }
        }
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int r10 = gb.b.r(20293, parcel);
        gb.b.g(parcel, 1, this.f20815a);
        ArrayList arrayList = new ArrayList();
        HashMap hashMap = this.f20816b;
        for (String str : hashMap.keySet()) {
            arrayList.add(new f(str, (Map) hashMap.get(str)));
        }
        gb.b.q(parcel, 2, arrayList, false);
        gb.b.m(parcel, 3, this.f20817c, false);
        gb.b.s(r10, parcel);
    }
}
