package f8;

import com.fastretailing.data.iq.entity.IqConfig;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: IqDataManagerImpl.kt */
/* loaded from: classes.dex */
public final class b<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f13610a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e<Object> f13611b;

    public b(String str, e<Object> eVar) {
        this.f13610a = str;
        this.f13611b = eVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0062, code lost:
    
        if (r0.equals("orderhistory") == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0079, code lost:
    
        r3.h.c(r3.f13619c.a(r5));
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0084, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x006b, code lost:
    
        if (r0.equals("login") == false) goto L25;
     */
    @Override // yq.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void accept(Object obj) {
        IqConfig it = (IqConfig) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String str = this.f13610a;
        int hashCode = str.hashCode();
        e<Object> eVar = this.f13611b;
        if (hashCode != 103149417) {
            if (hashCode != 152316294) {
                switch (hashCode) {
                    case 3398:
                        if (str.equals("l2")) {
                            eVar.f13621e.c(eVar.f13619c.a(it));
                            return;
                        }
                        break;
                    case 3399:
                        if (str.equals("l3")) {
                            eVar.f13622f.c(eVar.f13619c.a(it));
                            return;
                        }
                        break;
                    case 3400:
                        if (str.equals("l4")) {
                            eVar.f13623g.c(eVar.f13619c.a(it));
                            return;
                        }
                        break;
                }
            }
            eVar.f13624i.c(eVar.f13619c.a(it));
        }
    }
}
