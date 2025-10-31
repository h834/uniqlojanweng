package d2;

import androidx.profileinstaller.c;
import d2.j;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class i implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11310a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f11311b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f11312c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f11313d;

    public /* synthetic */ i(Object obj, int i10, int i11, Object obj2) {
        this.f11310a = i11;
        this.f11312c = obj;
        this.f11311b = i10;
        this.f11313d = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f11310a;
        int i11 = this.f11311b;
        Object obj = this.f11313d;
        Object obj2 = this.f11312c;
        switch (i10) {
            case 0:
                j.a aVar = (j.a) obj;
                Iterator it = ((CopyOnWriteArraySet) obj2).iterator();
                while (it.hasNext()) {
                    j.c cVar = (j.c) it.next();
                    if (!cVar.f11325d) {
                        if (i11 != -1) {
                            cVar.f11323b.a(i11);
                        }
                        cVar.f11324c = true;
                        aVar.invoke(cVar.f11322a);
                    }
                }
                return;
            case 1:
                ((androidx.profileinstaller.b) obj2).f5421b.b(i11, obj);
                return;
            default:
                ((c.InterfaceC0054c) obj2).b(i11, obj);
                return;
        }
    }
}
