package la;

import android.database.sqlite.SQLiteDatabase;
import ha.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import la.p;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class n implements p.a, f.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f22375a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f22376b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f22377c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f22378d;

    public /* synthetic */ n(ms.j jVar, Object obj, ms.j jVar2, ms.j jVar3) {
        this.f22375a = jVar;
        this.f22376b = obj;
        this.f22377c = jVar2;
        this.f22378d = jVar3;
    }

    @Override // la.p.a, fq.c, ba.g
    public final Object apply(Object obj) {
        p pVar = (p) this.f22375a;
        String str = (String) this.f22376b;
        Map map = (Map) this.f22377c;
        a.C0209a c0209a = (a.C0209a) this.f22378d;
        pVar.getClass();
        return (ha.a) p.n0(((SQLiteDatabase) obj).rawQuery(str, new String[0]), new l(pVar, map, c0209a, 2));
    }

    @Override // f.b
    public final void b(Object obj) {
        Function0 function0 = (Function0) this.f22375a;
        i.c this_getRegisterForActivityResult = (i.c) this.f22376b;
        Function0 function02 = (Function0) this.f22377c;
        Function0 function03 = (Function0) this.f22378d;
        Map map = (Map) obj;
        Intrinsics.checkNotNullParameter(this_getRegisterForActivityResult, "$this_getRegisterForActivityResult");
        Intrinsics.c(map);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            if (!((Boolean) entry.getValue()).booleanValue()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add((String) ((Map.Entry) it.next()).getKey());
        }
        if (!arrayList.isEmpty()) {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            Iterator it2 = arrayList.iterator();
            while (true) {
                String str = "explained";
                if (!it2.hasNext()) {
                    break;
                }
                Object next = it2.next();
                if (this_getRegisterForActivityResult.shouldShowRequestPermissionRationale((String) next)) {
                    str = "denied";
                }
                Object obj2 = linkedHashMap2.get(str);
                if (obj2 == null) {
                    obj2 = new ArrayList();
                    linkedHashMap2.put(str, obj2);
                }
                ((List) obj2).add(next);
            }
            if (((List) linkedHashMap2.get("denied")) != null && function02 != null) {
                function02.invoke();
            }
            if (((List) linkedHashMap2.get("explained")) != null && function03 != null) {
                function03.invoke();
                return;
            }
            return;
        }
        if (function0 != null) {
            function0.invoke();
        }
    }
}
