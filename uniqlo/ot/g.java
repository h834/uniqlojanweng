package ot;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: Options.java */
/* loaded from: classes2.dex */
public final class g implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f26933a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f26934b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f26935c = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f26936d = new HashMap();

    public final void a(e eVar) {
        boolean z10;
        String b9 = eVar.b();
        String str = eVar.f26927b;
        if (str != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            this.f26934b.put(str, eVar);
        }
        this.f26933a.put(b9, eVar);
    }

    public final boolean b(String str) {
        String N = a7.g.N(str);
        if (!this.f26933a.containsKey(N) && !this.f26934b.containsKey(N)) {
            return false;
        }
        return true;
    }

    public final String toString() {
        StringBuffer stringBuffer = new StringBuffer("[ Options: [ short ");
        stringBuffer.append(this.f26933a.toString());
        stringBuffer.append(" ] [ long ");
        stringBuffer.append(this.f26934b);
        stringBuffer.append(" ]");
        return stringBuffer.toString();
    }
}
