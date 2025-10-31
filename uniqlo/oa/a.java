package oa;

import ag.x;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import ba.e;
import java.util.HashMap;

/* compiled from: PriorityMapping.java */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final SparseArray<e> f25765a = new SparseArray<>();

    /* renamed from: b, reason: collision with root package name */
    public static final HashMap<e, Integer> f25766b;

    static {
        HashMap<e, Integer> hashMap = new HashMap<>();
        f25766b = hashMap;
        hashMap.put(e.DEFAULT, 0);
        hashMap.put(e.VERY_LOW, 1);
        hashMap.put(e.HIGHEST, 2);
        for (e eVar : hashMap.keySet()) {
            f25765a.append(f25766b.get(eVar).intValue(), eVar);
        }
    }

    public static int a(@NonNull e eVar) {
        Integer num = f25766b.get(eVar);
        if (num != null) {
            return num.intValue();
        }
        throw new IllegalStateException("PriorityMapping is missing known Priority value " + eVar);
    }

    @NonNull
    public static e b(int i10) {
        e eVar = f25765a.get(i10);
        if (eVar != null) {
            return eVar;
        }
        throw new IllegalArgumentException(x.f("Unknown Priority for value ", i10));
    }
}
