package ot;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: OptionGroup.java */
/* loaded from: classes2.dex */
public final class f implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f26931a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public String f26932b;

    public final String toString() {
        StringBuffer stringBuffer = new StringBuffer("[");
        Iterator it = this.f26931a.values().iterator();
        while (it.hasNext()) {
            e eVar = (e) it.next();
            if (eVar.f26926a != null) {
                stringBuffer.append("-");
                stringBuffer.append(eVar.f26926a);
            } else {
                stringBuffer.append("--");
                stringBuffer.append(eVar.f26927b);
            }
            stringBuffer.append(" ");
            stringBuffer.append(eVar.f26928c);
            if (it.hasNext()) {
                stringBuffer.append(", ");
            }
        }
        stringBuffer.append("]");
        return stringBuffer.toString();
    }
}
