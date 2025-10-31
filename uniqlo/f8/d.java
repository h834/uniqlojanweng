package f8;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: IqDataManagerImpl.kt */
/* loaded from: classes.dex */
public final class d<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f13615a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e<Object> f13616b;

    public d(String str, e<Object> eVar) {
        this.f13615a = str;
        this.f13616b = eVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0050, code lost:
    
        if (r0.equals("orderhistory") == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0061, code lost:
    
        r3.h.onError(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0066, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0059, code lost:
    
        if (r0.equals("login") == false) goto L25;
     */
    @Override // yq.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void accept(Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String str = this.f13615a;
        int hashCode = str.hashCode();
        e<Object> eVar = this.f13616b;
        if (hashCode != 103149417) {
            if (hashCode != 152316294) {
                switch (hashCode) {
                    case 3398:
                        if (str.equals("l2")) {
                            eVar.f13621e.onError(it);
                            return;
                        }
                        break;
                    case 3399:
                        if (str.equals("l3")) {
                            eVar.f13622f.onError(it);
                            return;
                        }
                        break;
                    case 3400:
                        if (str.equals("l4")) {
                            eVar.f13623g.onError(it);
                            return;
                        }
                        break;
                }
            }
            eVar.f13624i.onError(it);
        }
    }
}
