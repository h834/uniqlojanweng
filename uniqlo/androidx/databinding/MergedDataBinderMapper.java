package androidx.databinding;

import android.util.Log;
import android.view.View;
import h1.e;
import h1.f;
import h1.v;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public class MergedDataBinderMapper extends e {

    /* renamed from: a, reason: collision with root package name */
    public final HashSet f3062a = new HashSet();

    /* renamed from: b, reason: collision with root package name */
    public final CopyOnWriteArrayList f3063b = new CopyOnWriteArrayList();

    /* renamed from: c, reason: collision with root package name */
    public final CopyOnWriteArrayList f3064c = new CopyOnWriteArrayList();

    @Override // h1.e
    public final v b(f fVar, View view, int i10) {
        Iterator it = this.f3063b.iterator();
        while (it.hasNext()) {
            v b9 = ((e) it.next()).b(fVar, view, i10);
            if (b9 != null) {
                return b9;
            }
        }
        if (f()) {
            return b(fVar, view, i10);
        }
        return null;
    }

    @Override // h1.e
    public final v c(f fVar, View[] viewArr, int i10) {
        Iterator it = this.f3063b.iterator();
        while (it.hasNext()) {
            v c10 = ((e) it.next()).c(fVar, viewArr, i10);
            if (c10 != null) {
                return c10;
            }
        }
        if (f()) {
            return c(fVar, viewArr, i10);
        }
        return null;
    }

    @Override // h1.e
    public final int d(String str) {
        Iterator it = this.f3063b.iterator();
        while (it.hasNext()) {
            int d5 = ((e) it.next()).d(str);
            if (d5 != 0) {
                return d5;
            }
        }
        if (f()) {
            return d(str);
        }
        return 0;
    }

    public final void e(e eVar) {
        if (this.f3062a.add(eVar.getClass())) {
            this.f3063b.add(eVar);
            Iterator<e> it = eVar.a().iterator();
            while (it.hasNext()) {
                e(it.next());
            }
        }
    }

    public final boolean f() {
        CopyOnWriteArrayList copyOnWriteArrayList = this.f3064c;
        Iterator it = copyOnWriteArrayList.iterator();
        boolean z10 = false;
        while (it.hasNext()) {
            String str = (String) it.next();
            try {
                Class<?> cls = Class.forName(str);
                if (e.class.isAssignableFrom(cls)) {
                    e((e) cls.newInstance());
                    copyOnWriteArrayList.remove(str);
                    z10 = true;
                }
            } catch (ClassNotFoundException unused) {
            } catch (IllegalAccessException e10) {
                Log.e("MergedDataBinderMapper", "unable to add feature mapper for " + str, e10);
            } catch (InstantiationException e11) {
                Log.e("MergedDataBinderMapper", "unable to add feature mapper for " + str, e11);
            }
        }
        return z10;
    }
}
