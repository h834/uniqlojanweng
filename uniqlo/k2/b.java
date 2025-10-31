package k2;

import android.os.SystemClock;
import android.util.Pair;
import d2.y;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import xd.b0;
import xd.t;

/* compiled from: BaseUrlExclusionList.java */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f20563a;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f20564b;

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f20565c;

    /* renamed from: d, reason: collision with root package name */
    public final Random f20566d;

    public b() {
        Random random = new Random();
        this.f20565c = new HashMap();
        this.f20566d = random;
        this.f20563a = new HashMap();
        this.f20564b = new HashMap();
    }

    public static void a(Object obj, long j10, HashMap hashMap) {
        if (hashMap.containsKey(obj)) {
            Long l10 = (Long) hashMap.get(obj);
            int i10 = y.f11361a;
            j10 = Math.max(j10, l10.longValue());
        }
        hashMap.put(obj, Long.valueOf(j10));
    }

    public static void c(long j10, HashMap hashMap) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : hashMap.entrySet()) {
            if (((Long) entry.getValue()).longValue() <= j10) {
                arrayList.add(entry.getKey());
            }
        }
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            hashMap.remove(arrayList.get(i10));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ArrayList b(t tVar) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        HashMap hashMap = this.f20563a;
        c(elapsedRealtime, hashMap);
        HashMap hashMap2 = this.f20564b;
        c(elapsedRealtime, hashMap2);
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < tVar.size(); i10++) {
            l2.b bVar = (l2.b) tVar.get(i10);
            if (!hashMap.containsKey(bVar.f22055b) && !hashMap2.containsKey(Integer.valueOf(bVar.f22056c))) {
                arrayList.add(bVar);
            }
        }
        return arrayList;
    }

    public final l2.b d(t tVar) {
        ArrayList b9 = b(tVar);
        if (b9.size() < 2) {
            return (l2.b) b0.a(b9.iterator(), null);
        }
        int i10 = 0;
        Collections.sort(b9, new a(0));
        ArrayList arrayList = new ArrayList();
        int i11 = ((l2.b) b9.get(0)).f22056c;
        int i12 = 0;
        while (true) {
            if (i12 >= b9.size()) {
                break;
            }
            l2.b bVar = (l2.b) b9.get(i12);
            if (i11 != bVar.f22056c) {
                if (arrayList.size() == 1) {
                    return (l2.b) b9.get(0);
                }
            } else {
                arrayList.add(new Pair(bVar.f22055b, Integer.valueOf(bVar.f22057d)));
                i12++;
            }
        }
        HashMap hashMap = this.f20565c;
        l2.b bVar2 = (l2.b) hashMap.get(arrayList);
        if (bVar2 == null) {
            List subList = b9.subList(0, arrayList.size());
            int i13 = 0;
            for (int i14 = 0; i14 < subList.size(); i14++) {
                i13 += ((l2.b) subList.get(i14)).f22057d;
            }
            int nextInt = this.f20566d.nextInt(i13);
            int i15 = 0;
            while (true) {
                if (i10 < subList.size()) {
                    l2.b bVar3 = (l2.b) subList.get(i10);
                    i15 += bVar3.f22057d;
                    if (nextInt < i15) {
                        bVar2 = bVar3;
                        break;
                    }
                    i10++;
                } else {
                    bVar2 = (l2.b) aj.t.N(subList);
                    break;
                }
            }
            hashMap.put(arrayList, bVar2);
        }
        return bVar2;
    }
}
