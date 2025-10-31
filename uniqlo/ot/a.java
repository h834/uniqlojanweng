package ot;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

/* compiled from: CommandLine.java */
/* loaded from: classes2.dex */
public final class a implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    public final LinkedList f26917a = new LinkedList();

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f26918b = new ArrayList();

    public final boolean a(String str) {
        e eVar;
        ArrayList arrayList = this.f26918b;
        String N = a7.g.N(str);
        Iterator it = arrayList.iterator();
        while (true) {
            if (it.hasNext()) {
                eVar = (e) it.next();
                if (N.equals(eVar.f26926a) || N.equals(eVar.f26927b)) {
                    break;
                }
            } else {
                eVar = null;
                break;
            }
        }
        return arrayList.contains(eVar);
    }
}
