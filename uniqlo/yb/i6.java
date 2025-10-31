package yb;

import androidx.annotation.NonNull;
import com.google.android.gms.internal.measurement.zzfy;
import com.google.android.gms.internal.measurement.zzoe;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import w.g;

/* compiled from: com.google.android.gms:play-services-measurement@@22.1.2 */
/* loaded from: classes.dex */
public final class i6 {

    /* renamed from: a, reason: collision with root package name */
    public final String f37020a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f37021b;

    /* renamed from: c, reason: collision with root package name */
    public final zzfy.zzm f37022c;

    /* renamed from: d, reason: collision with root package name */
    public final BitSet f37023d;

    /* renamed from: e, reason: collision with root package name */
    public final BitSet f37024e;

    /* renamed from: f, reason: collision with root package name */
    public final Map<Integer, Long> f37025f;

    /* renamed from: g, reason: collision with root package name */
    public final w.b f37026g;
    public final /* synthetic */ g6 h;

    public i6() {
        throw null;
    }

    public i6(g6 g6Var, String str) {
        this.h = g6Var;
        this.f37020a = str;
        this.f37021b = true;
        this.f37023d = new BitSet();
        this.f37024e = new BitSet();
        this.f37025f = new w.b();
        this.f37026g = new w.b();
    }

    public final void a(@NonNull b bVar) {
        int a10 = bVar.a();
        Boolean bool = bVar.f36774a;
        if (bool != null) {
            this.f37024e.set(a10, bool.booleanValue());
        }
        Boolean bool2 = bVar.f36775b;
        if (bool2 != null) {
            this.f37023d.set(a10, bool2.booleanValue());
        }
        if (bVar.f36776c != null) {
            Integer valueOf = Integer.valueOf(a10);
            Map<Integer, Long> map = this.f37025f;
            Long l10 = map.get(valueOf);
            long longValue = bVar.f36776c.longValue() / 1000;
            if (l10 == null || longValue > l10.longValue()) {
                map.put(Integer.valueOf(a10), Long.valueOf(longValue));
            }
        }
        if (bVar.f36777d != null) {
            w.b bVar2 = this.f37026g;
            List list = (List) bVar2.getOrDefault(Integer.valueOf(a10), null);
            if (list == null) {
                list = new ArrayList();
                bVar2.put(Integer.valueOf(a10), list);
            }
            if (bVar.f()) {
                list.clear();
            }
            boolean zza = zzoe.zza();
            String str = this.f37020a;
            g6 g6Var = this.h;
            if (zza && g6Var.e().v(str, b0.f36815o0) && bVar.e()) {
                list.clear();
            }
            if (zzoe.zza() && g6Var.e().v(str, b0.f36815o0)) {
                long longValue2 = bVar.f36777d.longValue() / 1000;
                if (!list.contains(Long.valueOf(longValue2))) {
                    list.add(Long.valueOf(longValue2));
                    return;
                }
                return;
            }
            list.add(Long.valueOf(bVar.f36777d.longValue() / 1000));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public i6(g6 g6Var, String str, zzfy.zzm zzmVar, BitSet bitSet, BitSet bitSet2, w.b bVar, w.b bVar2) {
        this.h = g6Var;
        this.f37020a = str;
        this.f37023d = bitSet;
        this.f37024e = bitSet2;
        this.f37025f = bVar;
        this.f37026g = new w.b();
        Iterator it = ((g.c) bVar2.keySet()).iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            ArrayList arrayList = new ArrayList();
            arrayList.add((Long) bVar2.getOrDefault(num, null));
            this.f37026g.put(num, arrayList);
        }
        this.f37021b = false;
        this.f37022c = zzmVar;
    }
}
