package cg;

import ag.j0;
import ag.u0;
import ag.v0;
import aj.t;
import android.app.Application;
import io.grpc.ManagedChannelProvider;
import io.grpc.ManagedChannelRegistry;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.logging.Logger;
import mp.d0;
import mp.e0;

/* compiled from: ApiClientModule_ProvidesTestDeviceHelperFactory.java */
/* loaded from: classes2.dex */
public final class i implements rf.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7406a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a f7407b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f7408c;

    public /* synthetic */ i(Object obj, wr.a aVar, int i10) {
        this.f7406a = i10;
        this.f7408c = obj;
        this.f7407b = aVar;
    }

    @Override // wr.a
    public final Object get() {
        ManagedChannelRegistry managedChannelRegistry;
        List<ManagedChannelProvider> list;
        ManagedChannelProvider managedChannelProvider;
        switch (this.f7406a) {
            case 0:
                c cVar = (c) this.f7408c;
                u0 u0Var = (u0) this.f7407b.get();
                cVar.getClass();
                return new v0(u0Var);
            case 1:
                o1.d dVar = (o1.d) this.f7408c;
                String str = (String) this.f7407b.get();
                dVar.getClass();
                Logger logger = ManagedChannelRegistry.f17164c;
                synchronized (ManagedChannelRegistry.class) {
                    if (ManagedChannelRegistry.f17165d == null) {
                        List<ManagedChannelProvider> a10 = io.grpc.q.a(ManagedChannelProvider.class, ManagedChannelRegistry.a(), ManagedChannelProvider.class.getClassLoader(), new ManagedChannelRegistry.a());
                        ManagedChannelRegistry.f17165d = new ManagedChannelRegistry();
                        for (ManagedChannelProvider managedChannelProvider2 : a10) {
                            ManagedChannelRegistry.f17164c.fine("Service loader found " + managedChannelProvider2);
                            ManagedChannelRegistry managedChannelRegistry2 = ManagedChannelRegistry.f17165d;
                            synchronized (managedChannelRegistry2) {
                                t.n("isAvailable() returned false", managedChannelProvider2.b());
                                managedChannelRegistry2.f17166a.add(managedChannelProvider2);
                            }
                        }
                        ManagedChannelRegistry managedChannelRegistry3 = ManagedChannelRegistry.f17165d;
                        synchronized (managedChannelRegistry3) {
                            ArrayList arrayList = new ArrayList(managedChannelRegistry3.f17166a);
                            Collections.sort(arrayList, Collections.reverseOrder(new e0()));
                            managedChannelRegistry3.f17167b = Collections.unmodifiableList(arrayList);
                        }
                    }
                    managedChannelRegistry = ManagedChannelRegistry.f17165d;
                }
                synchronized (managedChannelRegistry) {
                    list = managedChannelRegistry.f17167b;
                }
                if (list.isEmpty()) {
                    managedChannelProvider = null;
                } else {
                    managedChannelProvider = list.get(0);
                }
                if (managedChannelProvider != null) {
                    d0 a11 = managedChannelProvider.a(str).a();
                    t.x(a11);
                    return a11;
                }
                throw new ManagedChannelProvider.ProviderNotFoundException();
            default:
                rg.b bVar = (rg.b) this.f7408c;
                Application application = (Application) this.f7407b.get();
                bVar.getClass();
                return new j0(application, "rate_limit_store_file");
        }
    }
}
