package gl;

import hl.a;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import lj.o0;
import n9.i;

/* compiled from: MemberViewModel.kt */
/* loaded from: classes2.dex */
public final class p extends ms.j implements Function1<hl.a, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f14905a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(j jVar) {
        super(1);
        this.f14905a = jVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(hl.a aVar) {
        Map<i.b, i.a> map;
        i.b bVar;
        hl.a it = aVar;
        Intrinsics.checkNotNullParameter(it, "it");
        j jVar = this.f14905a;
        jVar.getClass();
        n9.i iVar = new n9.i(new LinkedHashMap());
        Iterator<Map.Entry<String, a.C0213a>> it2 = it.f15962a.entrySet().iterator();
        while (true) {
            boolean hasNext = it2.hasNext();
            map = iVar.f24331a;
            if (!hasNext) {
                break;
            }
            Map.Entry<String, a.C0213a> next = it2.next();
            String key = next.getKey();
            a.C0213a value = next.getValue();
            i.b bVar2 = i.b.UNLINKED;
            if (Intrinsics.a(key, bVar2.getValue())) {
                map.put(bVar2, new i.a(value.f15963a, value.f15964b));
            } else {
                i.b bVar3 = i.b.REGISTERED;
                if (Intrinsics.a(key, bVar3.getValue())) {
                    map.put(bVar3, new i.a(value.f15963a, value.f15964b));
                } else {
                    i.b bVar4 = i.b.UNREGISTERED;
                    if (Intrinsics.a(key, bVar4.getValue())) {
                        map.put(bVar4, new i.a(value.f15963a, value.f15964b));
                    }
                }
            }
        }
        g9.h hVar = jVar.u;
        q8.r rVar = hVar.f14693a.f15701l;
        String str = null;
        if (rVar != null) {
            boolean j10 = rVar.j();
            h9.q qVar = hVar.f14693a;
            if (j10) {
                if (qVar.q().isEnabled()) {
                    bVar = i.b.REGISTERED;
                } else {
                    bVar = i.b.UNREGISTERED;
                }
            } else {
                bVar = i.b.UNLINKED;
            }
            jVar.O = iVar;
            jVar.P = bVar;
            boolean z10 = qVar.f15693c.f20726b;
            i.a aVar2 = map.get(bVar);
            if (aVar2 != null) {
                str = aVar2.f24333b;
            }
            String str2 = "";
            h1.o<String> oVar = jVar.K;
            if (z10) {
                oVar.s("");
            } else {
                String a10 = o0.a(str);
                if (a10 != null) {
                    str2 = a10;
                }
                oVar.s(str2);
            }
            return Unit.f21786a;
        }
        Intrinsics.k("accountPreferences");
        throw null;
    }
}
