package ja;

import android.content.Context;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import ka.b;
import ka.d;

/* compiled from: SchedulingConfigModule_ConfigFactory.java */
/* loaded from: classes.dex */
public final class d implements ga.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17883a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a f17884b;

    public /* synthetic */ d(wr.a aVar, int i10) {
        this.f17883a = i10;
        this.f17884b = aVar;
    }

    @Override // wr.a
    public final Object get() {
        int i10 = this.f17883a;
        wr.a aVar = this.f17884b;
        switch (i10) {
            case 0:
                na.a aVar2 = (na.a) aVar.get();
                HashMap hashMap = new HashMap();
                ba.e eVar = ba.e.DEFAULT;
                b.a aVar3 = new b.a();
                Set<d.b> emptySet = Collections.emptySet();
                if (emptySet != null) {
                    aVar3.f20752c = emptySet;
                    aVar3.f20750a = 30000L;
                    aVar3.f20751b = 86400000L;
                    hashMap.put(eVar, aVar3.a());
                    ba.e eVar2 = ba.e.HIGHEST;
                    b.a aVar4 = new b.a();
                    Set<d.b> emptySet2 = Collections.emptySet();
                    if (emptySet2 != null) {
                        aVar4.f20752c = emptySet2;
                        aVar4.f20750a = 1000L;
                        aVar4.f20751b = 86400000L;
                        hashMap.put(eVar2, aVar4.a());
                        ba.e eVar3 = ba.e.VERY_LOW;
                        b.a aVar5 = new b.a();
                        Set<d.b> emptySet3 = Collections.emptySet();
                        if (emptySet3 != null) {
                            aVar5.f20752c = emptySet3;
                            aVar5.f20750a = 86400000L;
                            aVar5.f20751b = 86400000L;
                            Set<d.b> unmodifiableSet = Collections.unmodifiableSet(new HashSet(Arrays.asList(d.b.DEVICE_IDLE)));
                            if (unmodifiableSet != null) {
                                aVar5.f20752c = unmodifiableSet;
                                hashMap.put(eVar3, aVar5.a());
                                if (aVar2 != null) {
                                    if (hashMap.keySet().size() >= ba.e.values().length) {
                                        new HashMap();
                                        return new ka.a(aVar2, hashMap);
                                    }
                                    throw new IllegalStateException("Not all priorities have been configured");
                                }
                                throw new NullPointerException("missing required property: clock");
                            }
                            throw new NullPointerException("Null flags");
                        }
                        throw new NullPointerException("Null flags");
                    }
                    throw new NullPointerException("Null flags");
                }
                throw new NullPointerException("Null flags");
            default:
                String packageName = ((Context) aVar.get()).getPackageName();
                if (packageName != null) {
                    return packageName;
                }
                throw new NullPointerException("Cannot return null from a non-@Nullable @Provides method");
        }
    }
}
