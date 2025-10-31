package androidx.activity;

import androidx.activity.k;
import f.g;
import g.a;

/* compiled from: ComponentActivity.java */
/* loaded from: classes.dex */
public final class i implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2026a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a.C0190a f2027b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k.a f2028c;

    public i(k.a aVar, int i10, a.C0190a c0190a) {
        this.f2028c = aVar;
        this.f2026a = i10;
        this.f2027b = c0190a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        f.b<O> bVar;
        T t7 = this.f2027b.f14507a;
        k.a aVar = this.f2028c;
        String str = (String) aVar.f13437a.get(Integer.valueOf(this.f2026a));
        if (str != null) {
            g.a aVar2 = (g.a) aVar.f13441e.get(str);
            if (aVar2 != null && (bVar = aVar2.f13444a) != 0) {
                if (aVar.f13440d.remove(str)) {
                    bVar.b(t7);
                }
            } else {
                aVar.f13443g.remove(str);
                aVar.f13442f.put(str, t7);
            }
        }
    }
}
